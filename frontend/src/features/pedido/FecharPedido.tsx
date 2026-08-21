import { useState, useEffect } from 'react'
import { useNavigate, useLocation } from 'react-router-dom'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Label } from '@/components/ui/label'
import { Select } from '@/components/ui/select'
import { Badge } from '@/components/ui/badge'
import { Pedido, ItemPedido, FormaDePag } from '@/types'
import { listarItensPorPedido, atualizarPedido } from '@/services/pedidoService'
import { listarProdutos } from '@/services/produtoService'

export function FecharPedido() {
  const navigate = useNavigate()
  const location = useLocation()
  const pedido = location.state?.pedido as Pedido

  const [itens, setItens] = useState<(ItemPedido & { produtoNome: string })[]>([])
  const [formaPagamento, setFormaPagamento] = useState<FormaDePag>('DINHEIRO')
  const [valorPago, setValorPago] = useState('')
  const [loading, setLoading] = useState(true)
  const [fechando, setFechando] = useState(false)

  useEffect(() => {
    if (!pedido) {
      navigate('/caixa/pedidos')
      return
    }

    Promise.all([listarItensPorPedido(pedido.id), listarProdutos()])
      .then(([itensData, produtos]) => {
        const itensComProduto = itensData.map(item => {
          const produto = produtos.find(p => p.id === item.idProduto)
          return { ...item, produtoNome: produto?.nome || 'Produto não encontrado' }
        })
        setItens(itensComProduto)
      })
      .finally(() => setLoading(false))
  }, [pedido, navigate])

  const troco = formaPagamento === 'DINHEIRO' && valorPago
    ? Math.max(0, parseFloat(valorPago) - pedido.valorTotal)
    : 0

  const handleFechar = async () => {
    setFechando(true)

    await atualizarPedido(pedido.id, {
      status: 'PAGO',
      formaDePag: formaPagamento,
      valorPago: formaPagamento === 'DINHEIRO' ? parseFloat(valorPago) : pedido.valorTotal,
      troco: formaPagamento === 'DINHEIRO' ? troco : 0,
    })

    setFechando(false)
    navigate('/caixa/pedidos')
  }

  if (loading) return <div className="text-center py-8">Carregando pedido...</div>

  return (
    <div className="max-w-2xl mx-auto">
      <h1 className="text-2xl font-bold mb-6">Fechar Pedido #{pedido.id}</h1>

      <Card className="mb-6">
        <CardHeader>
          <CardTitle>Itens do Pedido</CardTitle>
        </CardHeader>
        <CardContent>
          <div className="space-y-2">
            {itens.map((item) => (
              <div key={item.id} className="flex justify-between items-center p-2 bg-muted rounded">
                <span>{item.produtoNome} x{item.quantidade}</span>
                <span className="font-medium">R$ {(item.valor * item.quantidade).toFixed(2)}</span>
              </div>
            ))}
          </div>
          <div className="border-t mt-4 pt-4">
            <div className="flex justify-between text-lg font-bold">
              <span>Total</span>
              <span>R$ {pedido.valorTotal.toFixed(2)}</span>
            </div>
          </div>
        </CardContent>
      </Card>

      <Card>
        <CardHeader>
          <CardTitle>Pagamento</CardTitle>
        </CardHeader>
        <CardContent className="space-y-4">
          <div>
            <Label>Forma de Pagamento</Label>
            <Select value={formaPagamento} onChange={(e) => setFormaPagamento(e.target.value as FormaDePag)}>
              <option value="DINHEIRO">Dinheiro</option>
              <option value="PIX">PIX</option>
              <option value="CARTAO">Cartão</option>
            </Select>
          </div>

          {formaPagamento === 'DINHEIRO' && (
            <div>
              <Label>Valor Pago</Label>
              <Input
                type="number"
                step="0.01"
                value={valorPago}
                onChange={(e) => setValorPago(e.target.value)}
                placeholder="0.00"
              />
              {troco > 0 && (
                <div className="mt-2 p-3 bg-green-50 rounded-md">
                  <p className="text-green-800 font-medium">
                    Troco: R$ {troco.toFixed(2)}
                  </p>
                </div>
              )}
            </div>
          )}

          <Button
            className="w-full"
            size="lg"
            onClick={handleFechar}
            disabled={fechando || (formaPagamento === 'DINHEIRO' && (!valorPago || parseFloat(valorPago) < pedido.valorTotal))}
          >
            {fechando ? 'Fechando...' : 'Finalizar Pagamento'}
          </Button>
        </CardContent>
      </Card>
    </div>
  )
}
