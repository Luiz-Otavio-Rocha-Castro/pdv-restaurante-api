import { useState, useEffect } from 'react'
import { useNavigate } from 'react-router-dom'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { listarMesas, atualizarMesa } from '@/services/mesaService'
import { Mesa } from '@/types'

export function ListaMesas() {
  const [mesas, setMesas] = useState<Mesa[]>([])
  const [loading, setLoading] = useState(true)
  const navigate = useNavigate()

  useEffect(() => {
    listarMesas().then(setMesas).finally(() => setLoading(false))
  }, [])

  const handleLiberarMesa = async (mesa: Mesa) => {
    await atualizarMesa(mesa.id, { statusMesa: 'LIVRE' })
    setMesas(mesas.map(m => m.id === mesa.id ? { ...m, statusMesa: 'LIVRE' } : m))
  }

  if (loading) return <div className="text-center py-8">Carregando mesas...</div>

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Mesas</h1>
        <Button onClick={() => navigate('/garcom/novo-pedido')}>
          Novo Pedido
        </Button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {mesas.map((mesa) => (
          <Card key={mesa.id}>
            <CardHeader className="pb-2">
              <CardTitle className="flex items-center justify-between">
                <span>Mesa {mesa.id}</span>
                <Badge variant={mesa.statusMesa === 'LIVRE' ? 'success' : 'warning'}>
                  {mesa.statusMesa === 'LIVRE' ? 'Livre' : 'Ocupada'}
                </Badge>
              </CardTitle>
            </CardHeader>
            <CardContent>
              {mesa.statusMesa === 'OCUPADA' && (
                <div className="flex gap-2">
                  <Button
                    size="sm"
                    onClick={() => navigate('/garcom/novo-pedido', { state: { mesaId: mesa.id } })}
                  >
                    Ver Pedido
                  </Button>
                  <Button
                    size="sm"
                    variant="outline"
                    onClick={() => handleLiberarMesa(mesa)}
                  >
                    Liberar
                  </Button>
                </div>
              )}
              {mesa.statusMesa === 'LIVRE' && (
                <Button
                  size="sm"
                  onClick={() => navigate('/garcom/novo-pedido', { state: { mesaId: mesa.id } })}
                >
                  Abrir Pedido
                </Button>
              )}
            </CardContent>
          </Card>
        ))}
      </div>
    </div>
  )
}
