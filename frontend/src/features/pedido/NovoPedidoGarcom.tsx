import { useState, useEffect } from 'react'
import { useNavigate, useLocation } from 'react-router-dom'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Badge } from '@/components/ui/badge'
import { useCarrinhoStore } from '@/store/carrinhoStore'
import { listarProdutos } from '@/services/produtoService'
import { criarPedido, criarItemPedido } from '@/services/pedidoService'
import { Produto } from '@/types'

export function NovoPedidoGarcom() {
  const [produtos, setProdutos] = useState<Produto[]>([])
  const [loading, setLoading] = useState(true)
  const [busca, setBusca] = useState('')
  const [enviando, setEnviando] = useState(false)
  const navigate = useNavigate()
  const location = useLocation()
  const mesaId = location.state?.mesaId as number | null

  const { itens, adicionarItem, removerItem, atualizarQuantidade, setMesa, limpar, calcularTotal } = useCarrinhoStore()

  useEffect(() => {
    setMesa(mesaId)
    listarProdutos().then(setProdutos).finally(() => setLoading(false))
  }, [mesaId, setMesa])

  const produtosFiltrados = produtos.filter(p =>
    p.nome.toLowerCase().includes(busca.toLowerCase())
  )

  const handleEnviarPedido = async () => {
    if (itens.length === 0) return
    setEnviando(true)

    const pedido = await criarPedido({
      idMesa: mesaId,
      idUsuario: 1,
      hora: new Date(),
      valorTotal: calcularTotal(),
      status: 'ABERTO',
      formaDePag: null,
      troco: null,
      valorPago: null,
    })

    for (const item of itens) {
      await criarItemPedido({
        idPedido: pedido.id,
        idProduto: item.produto.id,
        quantidade: item.quantidade,
        valor: item.valor,
        status: 'PENDENTE',
      })
    }

    limpar()
    setEnviando(false)
    navigate('/garcom/mesas')
  }

  if (loading) return <div className="text-center py-8">Carregando cardápio...</div>

  return (
    <div className="flex gap-6">
      <div className="flex-1">
        <h1 className="text-2xl font-bold mb-4">
          {mesaId ? `Novo Pedido - Mesa ${mesaId}` : 'Novo Pedido'}
        </h1>

        <Input
          placeholder="Buscar produto..."
          value={busca}
          onChange={(e) => setBusca(e.target.value)}
          className="mb-4"
        />

        <div className="grid grid-cols-1 md:grid-cols-2 gap-3">
          {produtosFiltrados.map((produto) => (
            <Card key={produto.id} className="cursor-pointer hover:bg-muted/50 transition-colors">
              <CardContent className="p-4">
                <div className="flex items-center justify-between">
                  <div>
                    <p className="font-medium">{produto.nome}</p>
                    <p className="text-sm text-muted-foreground">{produto.categoria}</p>
                    <p className="text-lg font-bold mt-1">
                      R$ {produto.custo.toFixed(2)}
                    </p>
                  </div>
                  <Button size="sm" onClick={() => adicionarItem(produto, 1)}>
                    Adicionar
                  </Button>
                </div>
              </CardContent>
            </Card>
          ))}
        </div>
      </div>

      <div className="w-80">
        <Card className="sticky top-4">
          <CardHeader>
            <CardTitle>Pedido</CardTitle>
          </CardHeader>
          <CardContent>
            {itens.length === 0 ? (
              <p className="text-muted-foreground text-sm">Nenhum item adicionado</p>
            ) : (
              <>
                <div className="space-y-3 mb-4">
                  {itens.map((item) => (
                    <div key={item.produto.id} className="flex items-center justify-between gap-2">
                      <div className="flex-1">
                        <p className="text-sm font-medium">{item.produto.nome}</p>
                        <p className="text-xs text-muted-foreground">
                          R$ {(item.valor * item.quantidade).toFixed(2)}
                        </p>
                      </div>
                      <div className="flex items-center gap-1">
                        <Button
                          size="sm"
                          variant="outline"
                          className="h-7 w-7 p-0"
                          onClick={() => atualizarQuantidade(item.produto.id, item.quantidade - 1)}
                        >
                          -
                        </Button>
                        <span className="w-6 text-center text-sm">{item.quantidade}</span>
                        <Button
                          size="sm"
                          variant="outline"
                          className="h-7 w-7 p-0"
                          onClick={() => atualizarQuantidade(item.produto.id, item.quantidade + 1)}
                        >
                          +
                        </Button>
                        <Button
                          size="sm"
                          variant="ghost"
                          className="h-7 w-7 p-0 text-destructive"
                          onClick={() => removerItem(item.produto.id)}
                        >
                          x
                        </Button>
                      </div>
                    </div>
                  ))}
                </div>

                <div className="border-t pt-3">
                  <div className="flex justify-between font-bold">
                    <span>Total</span>
                    <span>R$ {calcularTotal().toFixed(2)}</span>
                  </div>
                </div>

                <Button
                  className="w-full mt-4"
                  onClick={handleEnviarPedido}
                  disabled={enviando}
                >
                  {enviando ? 'Enviando...' : 'Enviar para Cozinha'}
                </Button>
              </>
            )}
          </CardContent>
        </Card>
      </div>
    </div>
  )
}
