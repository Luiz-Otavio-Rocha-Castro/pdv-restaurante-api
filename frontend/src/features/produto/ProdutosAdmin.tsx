import { useState, useEffect } from 'react'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogFooter } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { listarProdutos, criarProduto, atualizarProduto, excluirProduto } from '@/services/produtoService'
import { Produto } from '@/types'

export function ProdutosAdmin() {
  const [produtos, setProdutos] = useState<Produto[]>([])
  const [loading, setLoading] = useState(true)
  const [dialogOpen, setDialogOpen] = useState(false)
  const [produtoEditando, setProdutoEditando] = useState<Produto | null>(null)
  const [nome, setNome] = useState('')
  const [custo, setCusto] = useState('')
  const [categoria, setCategoria] = useState('')

  const carregarProdutos = async () => {
    await listarProdutos().then(setProdutos).finally(() => setLoading(false))
  }

  useEffect(() => { carregarProdutos() }, [])

  const abrirNovo = () => {
    setProdutoEditando(null)
    setNome('')
    setCusto('')
    setCategoria('')
    setDialogOpen(true)
  }

  const abrirEditar = (produto: Produto) => {
    setProdutoEditando(produto)
    setNome(produto.nome)
    setCusto(produto.custo.toString())
    setCategoria(produto.categoria)
    setDialogOpen(true)
  }

  const handleSalvar = async () => {
    if (produtoEditando) {
      await atualizarProduto(produtoEditando.id, { nome, custo: parseFloat(custo), categoria })
    } else {
      await criarProduto({ nome, custo: parseFloat(custo), categoria })
    }
    setDialogOpen(false)
    carregarProdutos()
  }

  const handleExcluir = async (id: number) => {
    if (confirm('Tem certeza?')) {
      await excluirProduto(id)
      carregarProdutos()
    }
  }

  if (loading) return <div className="text-center py-8">Carregando produtos...</div>

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Produtos</h1>
        <Button onClick={abrirNovo}>Novo Produto</Button>
      </div>

      <Card>
        <CardContent className="p-0">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>ID</TableHead>
                <TableHead>Nome</TableHead>
                <TableHead>Categoria</TableHead>
                <TableHead>Custo</TableHead>
                <TableHead className="w-32">Ações</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {produtos.map((produto) => (
                <TableRow key={produto.id}>
                  <TableCell>{produto.id}</TableCell>
                  <TableCell>{produto.nome}</TableCell>
                  <TableCell>{produto.categoria}</TableCell>
                  <TableCell>R$ {produto.custo.toFixed(2)}</TableCell>
                  <TableCell>
                    <div className="flex gap-2">
                      <Button size="sm" variant="outline" onClick={() => abrirEditar(produto)}>
                        Editar
                      </Button>
                      <Button size="sm" variant="destructive" onClick={() => handleExcluir(produto.id)}>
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
            <DialogTitle>{produtoEditando ? 'Editar Produto' : 'Novo Produto'}</DialogTitle>
          </DialogHeader>
          <div className="space-y-4 py-4">
            <div>
              <Label>Nome</Label>
              <Input value={nome} onChange={(e) => setNome(e.target.value)} />
            </div>
            <div>
              <Label>Custo</Label>
              <Input type="number" step="0.01" value={custo} onChange={(e) => setCusto(e.target.value)} />
            </div>
            <div>
              <Label>Categoria</Label>
              <Input value={categoria} onChange={(e) => setCategoria(e.target.value)} />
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
