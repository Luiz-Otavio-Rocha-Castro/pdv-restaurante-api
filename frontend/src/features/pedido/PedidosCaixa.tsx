import { useState, useEffect } from 'react'
import { useNavigate } from 'react-router-dom'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Badge } from '@/components/ui/badge'
import { Select } from '@/components/ui/select'
import { listarPedidos, atualizarPedido } from '@/services/pedidoService'
import { Pedido } from '@/types'

export function PedidosCaixa() {
  const [pedidos, setPedidos] = useState<Pedido[]>([])
  const [loading, setLoading] = useState(true)
  const [busca, setBusca] = useState('')
  const [filtroStatus, setFiltroStatus] = useState('TODOS')
  const navigate = useNavigate()

  useEffect(() => {
    listarPedidos().then(setPedidos).finally(() => setLoading(false))
  }, [])

  const pedidosFiltrados = pedidos.filter(p => {
    const matchBusca = busca === '' || p.id.toString().includes(busca) || (p.idMesa && p.idMesa.toString().includes(busca))
    const matchStatus = filtroStatus === 'TODOS' || p.status === filtroStatus
    return matchBusca && matchStatus
  })

  const handleFecharPedido = async (pedido: Pedido) => {
    navigate('/caixa/fechar-pedido', { state: { pedido } })
  }

  if (loading) return <div className="text-center py-8">Carregando pedidos...</div>

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Caixa - Pedidos</h1>
        <Button onClick={() => navigate('/caixa/novo-pedido')}>
          Novo Pedido Balcão
        </Button>
      </div>

      <div className="flex gap-4 mb-6">
        <Input
          placeholder="Buscar por número ou mesa..."
          value={busca}
          onChange={(e) => setBusca(e.target.value)}
          className="max-w-xs"
        />
        <Select value={filtroStatus} onChange={(e) => setFiltroStatus(e.target.value)}>
          <option value="TODOS">Todos</option>
          <option value="ABERTO">Abertos</option>
          <option value="EM_PREPARO">Em Preparo</option>
          <option value="ENTREGUE">Entregues</option>
          <option value="PAGO">Pagos</option>
        </Select>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {pedidosFiltrados.map((pedido) => (
          <Card key={pedido.id}>
            <CardHeader className="pb-2">
              <CardTitle className="flex items-center justify-between">
                <span>Pedido #{pedido.id}</span>
                <Badge variant={
                  pedido.status === 'PAGO' ? 'success' :
                  pedido.status === 'ENTREGUE' ? 'default' :
                  pedido.status === 'EM_PREPARO' ? 'warning' : 'secondary'
                }>
                  {pedido.status}
                </Badge>
              </CardTitle>
            </CardHeader>
            <CardContent>
              <div className="space-y-2 text-sm">
                <p><strong>Mesa:</strong> {pedido.idMesa || 'Balcão'}</p>
                <p><strong>Valor:</strong> R$ {pedido.valorTotal.toFixed(2)}</p>
                <p><strong>Hora:</strong> {new Date(pedido.hora).toLocaleTimeString('pt-BR')}</p>
                {pedido.formaDePag && (
                  <p><strong>Pagamento:</strong> {pedido.formaDePag}</p>
                )}
              </div>
              <div className="mt-4 flex gap-2">
                {(pedido.status === 'ENTREGUE' || pedido.status === 'EM_PREPARO') && (
                  <Button size="sm" onClick={() => handleFecharPedido(pedido)}>
                    Fechar Pedido
                  </Button>
                )}
                {pedido.status === 'ABERTO' && (
                  <Button size="sm" variant="outline" disabled>
                    Aguardando...
                  </Button>
                )}
              </div>
            </CardContent>
          </Card>
        ))}
      </div>
    </div>
  )
}
