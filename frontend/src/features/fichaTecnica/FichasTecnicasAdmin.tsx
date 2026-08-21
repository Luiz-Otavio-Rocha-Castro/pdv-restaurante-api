import { useState, useEffect } from 'react'
import { Card, CardContent } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogFooter } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { Select } from '@/components/ui/select'
import { listarFichasTecnicas, criarFichaTecnica, atualizarFichaTecnica, excluirFichaTecnica } from '@/services/fichaTecnicaService'
import { listarProdutos } from '@/services/produtoService'
import { listarInsumos } from '@/services/insumoService'
import { FichaTecnica, Produto, Insumo } from '@/types'

export function FichasTecnicasAdmin() {
  const [fichas, setFichas] = useState<FichaTecnica[]>([])
  const [produtos, setProdutos] = useState<Produto[]>([])
  const [insumos, setInsumos] = useState<Insumo[]>([])
  const [loading, setLoading] = useState(true)
  const [dialogOpen, setDialogOpen] = useState(false)
  const [fichaEditando, setFichaEditando] = useState<FichaTecnica | null>(null)
  const [produtoId, setProdutoId] = useState('')
  const [insumoId, setInsumoId] = useState('')
  const [qtdInsumo, setQtdInsumo] = useState('')

  const carregarDados = async () => {
    const [fichasData, produtosData, insumosData] = await Promise.all([
      listarFichasTecnicas(),
      listarProdutos(),
      listarInsumos(),
    ])
    setFichas(fichasData)
    setProdutos(produtosData)
    setInsumos(insumosData)
    setLoading(false)
  }

  useEffect(() => { carregarDados() }, [])

  const getProdutoNome = (id: number) => produtos.find(p => p.id === id)?.nome || '-'
  const getInsumoNome = (id: number) => insumos.find(i => i.id === id)?.nome || '-'

  const abrirNovo = () => {
    setFichaEditando(null)
    setProdutoId('')
    setInsumoId('')
    setQtdInsumo('')
    setDialogOpen(true)
  }

  const abrirEditar = (ficha: FichaTecnica) => {
    setFichaEditando(ficha)
    setProdutoId(ficha.idProduto.toString())
    setInsumoId(ficha.idInsumo.toString())
    setQtdInsumo(ficha.qntdInsumo.toString())
    setDialogOpen(true)
  }

  const handleSalvar = async () => {
    const dados = {
      idProduto: parseInt(produtoId),
      idInsumo: parseInt(insumoId),
      qntdInsumo: parseFloat(qtdInsumo),
    }
    if (fichaEditando) {
      await atualizarFichaTecnica(fichaEditando.id, dados)
    } else {
      await criarFichaTecnica(dados)
    }
    setDialogOpen(false)
    carregarDados()
  }

  const handleExcluir = async (id: number) => {
    if (confirm('Tem certeza?')) {
      await excluirFichaTecnica(id)
      carregarDados()
    }
  }

  if (loading) return <div className="text-center py-8">Carregando fichas técnicas...</div>

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Fichas Técnicas</h1>
        <Button onClick={abrirNovo}>Nova Ficha</Button>
      </div>

      <Card>
        <CardContent className="p-0">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>ID</TableHead>
                <TableHead>Produto</TableHead>
                <TableHead>Insumo</TableHead>
                <TableHead>Qtd Insumo</TableHead>
                <TableHead className="w-32">Ações</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {fichas.map((ficha) => (
                <TableRow key={ficha.id}>
                  <TableCell>{ficha.id}</TableCell>
                  <TableCell>{getProdutoNome(ficha.idProduto)}</TableCell>
                  <TableCell>{getInsumoNome(ficha.idInsumo)}</TableCell>
                  <TableCell>{ficha.qntdInsumo}</TableCell>
                  <TableCell>
                    <div className="flex gap-2">
                      <Button size="sm" variant="outline" onClick={() => abrirEditar(ficha)}>
                        Editar
                      </Button>
                      <Button size="sm" variant="destructive" onClick={() => handleExcluir(ficha.id)}>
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
            <DialogTitle>{fichaEditando ? 'Editar Ficha' : 'Nova Ficha'}</DialogTitle>
          </DialogHeader>
          <div className="space-y-4 py-4">
            <div>
              <Label>Produto</Label>
              <Select value={produtoId} onChange={(e) => setProdutoId(e.target.value)}>
                <option value="">Selecione...</option>
                {produtos.map(p => (
                  <option key={p.id} value={p.id}>{p.nome}</option>
                ))}
              </Select>
            </div>
            <div>
              <Label>Insumo</Label>
              <Select value={insumoId} onChange={(e) => setInsumoId(e.target.value)}>
                <option value="">Selecione...</option>
                {insumos.map(i => (
                  <option key={i.id} value={i.id}>{i.nome}</option>
                ))}
              </Select>
            </div>
            <div>
              <Label>Quantidade do Insumo</Label>
              <Input type="number" step="0.01" value={qtdInsumo} onChange={(e) => setQtdInsumo(e.target.value)} />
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
