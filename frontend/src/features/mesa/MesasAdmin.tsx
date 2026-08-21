import { useState, useEffect } from 'react'
import { Card, CardContent } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogFooter } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { Select } from '@/components/ui/select'
import { Badge } from '@/components/ui/badge'
import { listarMesas, criarMesa, atualizarMesa, excluirMesa } from '@/services/mesaService'
import { Mesa } from '@/types'

export function MesasAdmin() {
  const [mesas, setMesas] = useState<Mesa[]>([])
  const [loading, setLoading] = useState(true)
  const [dialogOpen, setDialogOpen] = useState(false)
  const [mesaEditando, setMesaEditando] = useState<Mesa | null>(null)
  const [status, setStatus] = useState<'LIVRE' | 'OCUPADA'>('LIVRE')

  const carregarMesas = async () => {
    await listarMesas().then(setMesas).finally(() => setLoading(false))
  }

  useEffect(() => { carregarMesas() }, [])

  const abrirNovo = () => {
    setMesaEditando(null)
    setStatus('LIVRE')
    setDialogOpen(true)
  }

  const abrirEditar = (mesa: Mesa) => {
    setMesaEditando(mesa)
    setStatus(mesa.statusMesa)
    setDialogOpen(true)
  }

  const handleSalvar = async () => {
    if (mesaEditando) {
      await atualizarMesa(mesaEditando.id, { statusMesa: status })
    } else {
      await criarMesa({ statusMesa: status })
    }
    setDialogOpen(false)
    carregarMesas()
  }

  const handleExcluir = async (id: number) => {
    if (confirm('Tem certeza?')) {
      await excluirMesa(id)
      carregarMesas()
    }
  }

  if (loading) return <div className="text-center py-8">Carregando mesas...</div>

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Mesas</h1>
        <Button onClick={abrirNovo}>Nova Mesa</Button>
      </div>

      <Card>
        <CardContent className="p-0">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>ID</TableHead>
                <TableHead>Status</TableHead>
                <TableHead className="w-32">Ações</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {mesas.map((mesa) => (
                <TableRow key={mesa.id}>
                  <TableCell>{mesa.id}</TableCell>
                  <TableCell>
                    <Badge variant={mesa.statusMesa === 'LIVRE' ? 'success' : 'warning'}>
                      {mesa.statusMesa === 'LIVRE' ? 'Livre' : 'Ocupada'}
                    </Badge>
                  </TableCell>
                  <TableCell>
                    <div className="flex gap-2">
                      <Button size="sm" variant="outline" onClick={() => abrirEditar(mesa)}>
                        Editar
                      </Button>
                      <Button size="sm" variant="destructive" onClick={() => handleExcluir(mesa.id)}>
                        Excluir
                      </Button>
                    </div>
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </CardContent>
      </Card>

      <Dialog open={dialogOpen} onOpenChange={setDialogOpen}>
        <DialogContent>
          <DialogHeader>
            <DialogTitle>{mesaEditando ? 'Editar Mesa' : 'Nova Mesa'}</DialogTitle>
          </DialogHeader>
          <div className="space-y-4 py-4">
            <div>
              <Label>Status</Label>
              <Select value={status} onChange={(e) => setStatus(e.target.value as 'LIVRE' | 'OCUPADA')}>
                <option value="LIVRE">Livre</option>
                <option value="OCUPADA">Ocupada</option>
              </Select>
            </div>
          </div>
          <DialogFooter>
            <Button variant="outline" onClick={() => setDialogOpen(false)}>Cancelar</Button>
            <Button onClick={handleSalvar}>Salvar</Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>
    </div>
  )
}
