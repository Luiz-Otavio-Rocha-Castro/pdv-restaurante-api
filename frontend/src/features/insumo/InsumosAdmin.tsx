import { useState, useEffect } from 'react'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogFooter } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { Badge } from '@/components/ui/badge'
import { listarInsumos, criarInsumo, atualizarInsumo, excluirInsumo } from '@/services/insumoService'
import { Insumo } from '@/types'

export function InsumosAdmin() {
  const [insumos, setInsumos] = useState<Insumo[]>([])
  const [loading, setLoading] = useState(true)
  const [dialogOpen, setDialogOpen] = useState(false)
  const [insumoEditando, setInsumoEditando] = useState<Insumo | null>(null)
  const [nome, setNome] = useState('')
  const [qtdAtual, setQtdAtual] = useState('')
  const [qtdMinima, setQtdMinima] = useState('')
  const [unidade, setUnidade] = useState('')

  const carregarInsumos = async () => {
    await listarInsumos().then(setInsumos).finally(() => setLoading(false))
  }

  useEffect(() => { carregarInsumos() }, [])

  const abrirNovo = () => {
    setInsumoEditando(null)
    setNome('')
    setQtdAtual('')
    setQtdMinima('')
    setUnidade('')
    setDialogOpen(true)
  }

  const abrirEditar = (insumo: Insumo) => {
    setInsumoEditando(insumo)
    setNome(insumo.nome)
    setQtdAtual(insumo.quantidadeAtual.toString())
    setQtdMinima(insumo.quantidadeMinima.toString())
    setUnidade(insumo.unidadeMedida)
    setDialogOpen(true)
  }

  const handleSalvar = async () => {
    const dados = {
      nome,
      quantidadeAtual: parseFloat(qtdAtual),
      quantidadeMinima: parseFloat(qtdMinima),
      unidadeMedida: unidade,
    }
    if (insumoEditando) {
      await atualizarInsumo(insumoEditando.id, dados)
    } else {
      await criarInsumo(dados)
    }
    setDialogOpen(false)
    carregarInsumos()
  }

  const handleExcluir = async (id: number) => {
    if (confirm('Tem certeza?')) {
      await excluirInsumo(id)
      carregarInsumos()
    }
  }

  if (loading) return <div className="text-center py-8">Carregando insumos...</div>

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Insumos</h1>
        <Button onClick={abrirNovo}>Novo Insumo</Button>
      </div>

      <Card>
        <CardContent className="p-0">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>ID</TableHead>
                <TableHead>Nome</TableHead>
                <TableHead>Qtd Atual</TableHead>
                <TableHead>Qtd Mínima</TableHead>
                <TableHead>Unidade</TableHead>
                <TableHead>Status</TableHead>
                <TableHead className="w-32">Ações</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {insumos.map((insumo) => (
                <TableRow key={insumo.id}>
                  <TableCell>{insumo.id}</TableCell>
                  <TableCell>{insumo.nome}</TableCell>
                  <TableCell>{insumo.quantidadeAtual}</TableCell>
                  <TableCell>{insumo.quantidadeMinima}</TableCell>
                  <TableCell>{insumo.unidadeMedida}</TableCell>
                  <TableCell>
                    <Badge variant={insumo.quantidadeAtual <= insumo.quantidadeMinima ? 'destructive' : 'success'}>
                      {insumo.quantidadeAtual <= insumo.quantidadeMinima ? 'Baixo' : 'OK'}
                    </Badge>
                  </TableCell>
                  <TableCell>
                    <div className="flex gap-2">
                      <Button size="sm" variant="outline" onClick={() => abrirEditar(insumo)}>
                        Editar
                      </Button>
                      <Button size="sm" variant="destructive" onClick={() => handleExcluir(insumo.id)}>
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
            <DialogTitle>{insumoEditando ? 'Editar Insumo' : 'Novo Insumo'}</DialogTitle>
          </DialogHeader>
          <div className="space-y-4 py-4">
            <div>
              <Label>Nome</Label>
              <Input value={nome} onChange={(e) => setNome(e.target.value)} />
            </div>
            <div>
              <Label>Quantidade Atual</Label>
              <Input type="number" step="0.01" value={qtdAtual} onChange={(e) => setQtdAtual(e.target.value)} />
            </div>
            <div>
              <Label>Quantidade Mínima</Label>
              <Input type="number" step="0.01" value={qtdMinima} onChange={(e) => setQtdMinima(e.target.value)} />
            </div>
            <div>
              <Label>Unidade de Medida</Label>
              <Input value={unidade} onChange={(e) => setUnidade(e.target.value)} placeholder="kg, l, un..." />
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
