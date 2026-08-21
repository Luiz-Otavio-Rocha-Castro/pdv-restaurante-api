import { useState, useEffect } from 'react'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { listarPedidos, listarItensPorPedido, atualizarItemPedido, atualizarPedido } from '@/services/pedidoService'
import { Pedido, ItemPedido, Produto } from '@/types'
import { listarProdutos } from '@/services/produtoService'

interface PedidoComItens extends Pedido {
  itens: (ItemPedido & { produtoNome: string })[]
}

export function PedidosCozinha() {
  const [pedidos, setPedidos] = useState<PedidoComItens[]>([])
  const [loading, setLoading] = useState(true)

  const carregarPedidos = async () => {
    const [pedidosData, produtos] = await Promise.all([
      listarPedidos(),
      listarProdutos()
    ])

    const pedidosComItens = await Promise.all(
      pedidosData
        .filter(p => p.status === 'ABERTO' || p.status === 'EM_PREPARO')
        .map(async (pedido) => {
          const itens = await listarItensPorPedido(pedido.id)
          const itensComProduto = itens.map(item => {
            const produto = produtos.find(p => p.id === item.idProduto)
            return { ...item, produtoNome: produto?.nome || 'Produto não encontrado' }
          })
          return { ...pedido, itens: itensComProduto }
        })
    )

    setPedidos(pedidosComItens)
    setLoading(false)
  }

  useEffect(() => {
    carregarPedidos()
  }, [])

  const handleMarcarPronto = async (item: ItemPedido) => {
    await atualizarItemPedido(item.id, { status: 'PRONTO' })

    const pedido = pedidos.find(p => p.id === item.idPedido)
    if (pedido) {
      const todosProntos = pedido.itens.every(i => i.id === item.id || i.status === 'PRONTO')
      if (todosProntos) {
        await atualizarPedido(pedido.id, { status: 'ENTREGUE' })
      }
    }

    carregarPedidos()
  }

  const handleIniciarPreparo = async (item: ItemPedido) => {
    await atualizarItemPedido(item.id, { status: 'EM_PREPARO' })
    await atualizarPedido(item.idPedido, { status: 'EM_PREPARO' })
    carregarPedidos()
  }

  if (loading) return <div className="text-center py-8">Carregando pedidos...</div>

  return (
    <div>
      <h1 className="text-2xl font-bold mb-6">Cozinha - Pedidos</h1>

      {pedidos.length === 0 ? (
        <p className="text-muted-foreground">Nenhum pedido pendente</p>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
          {pedidos.map((pedido) => (
            <Card key={pedido.id}>
              <CardHeader className="pb-2">
                <CardTitle className="flex items-center justify-between text-lg">
                  <span>Pedido #{pedido.id}</span>
                  <Badge variant={pedido.status === 'EM_PREPARO' ? 'warning' : 'default'}>
                    {pedido.status === 'ABERTO' ? 'Novo' : 'Em Preparo'}
                  </Badge>
                </CardTitle>
                <p className="text-sm text-muted-foreground">
                  Mesa {pedido.idMesa || 'Balcão'} •{' '}
                  {new Date(pedido.hora).toLocaleTimeString('pt-BR')}
                </p>
              </CardHeader>
              <CardContent>
                <div className="space-y-2">
                  {pedido.itens.map((item) => (
                    <div
                      key={item.id}
                      className="flex items-center justify-between p-2 rounded bg-muted"
                    >
                      <div className="flex-1">
                        <p className="text-sm font-medium">{item.produtoNome}</p>
                        <p className="text-xs text-muted-foreground">
                          Qtd: {item.quantidade}
                        </p>
                      </div>
                      <div className="flex items-center gap-2">
                        <Badge variant={
                          item.status === 'PRONTO' ? 'success' :
                          item.status === 'EM_PREPARO' ? 'warning' : 'secondary'
                        }>
                          {item.status}
                        </Badge>
                        {item.status === 'PENDENTE' && (
                          <Button
                            size="sm"
                            variant="outline"
                            onClick={() => handleIniciarPreparo(item)}
                          >
                            Iniciar
                          </Button>
                        )}
                        {item.status !== 'PRONTO' && (
                          <Button
                            size="sm"
                            onClick={() => handleMarcarPronto(item)}
                          >
                            Pronto
                          </Button>
                        )}
                      </div>
                    </div>
                  ))}
                </div>
              </CardContent>
            </Card>
          ))}
        </div>
      )}
    </div>
  )
}
