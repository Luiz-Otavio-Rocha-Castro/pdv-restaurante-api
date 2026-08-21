import { useState, useEffect } from 'react'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { listarInsumos } from '@/services/insumoService'
import { Insumo } from '@/types'

export function EstoqueBaixo() {
  const [insumos, setInsumos] = useState<Insumo[]>([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    listarInsumos().then((data) => {
      const baixos = data.filter(i => i.quantidadeAtual <= i.quantidadeMinima)
      setInsumos(baixos)
      setLoading(false)
    })
  }, [])

  if (loading) return <div className="text-center py-8">Carregando...</div>

  return (
    <div>
      <h1 className="text-2xl font-bold mb-6">Alerta de Estoque Baixo</h1>

      {insumos.length === 0 ? (
        <Card>
          <CardContent className="py-8 text-center">
            <p className="text-muted-foreground">Todos os insumos estão com estoque adequado</p>
          </CardContent>
        </Card>
      ) : (
        <Card>
          <CardHeader>
            <CardTitle className="text-destructive">
              {insumos.length} insumo(s) abaixo do mínimo
            </CardTitle>
          </CardHeader>
          <CardContent>
            <Table>
              <TableHeader>
                <TableRow>
                  <TableHead>Insumo</TableHead>
                  <TableHead>Qtd Atual</TableHead>
                  <TableHead>Qtd Mínima</TableHead>
                  <TableHead>Unidade</TableHead>
                  <TableHead>Status</TableHead>
                </TableRow>
              </TableHeader>
              <TableBody>
                {insumos.map((insumo) => (
                  <TableRow key={insumo.id}>
                    <TableCell className="font-medium">{insumo.nome}</TableCell>
                    <TableCell className="text-destructive font-bold">
                      {insumo.quantidadeAtual}
                    </TableCell>
                    <TableCell>{insumo.quantidadeMinima}</TableCell>
                    <TableCell>{insumo.unidadeMedida}</TableCell>
                    <TableCell>
                      <Badge variant="destructive">Estoque Baixo</Badge>
                    </TableCell>
                  </TableRow>
                ))}
              </TableBody>
            </Table>
          </CardContent>
        </Card>
      )}
    </div>
  )
}
