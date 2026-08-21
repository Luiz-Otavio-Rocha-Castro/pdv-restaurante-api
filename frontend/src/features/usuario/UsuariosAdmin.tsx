import { useState, useEffect } from 'react'
import { Card, CardContent } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table'
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogFooter } from '@/components/ui/dialog'
import { Label } from '@/components/ui/label'
import { Select } from '@/components/ui/select'
import { Badge } from '@/components/ui/badge'
import { listarUsuarios, criarUsuario, atualizarUsuario, excluirUsuario } from '@/services/usuarioService'
import { Usuario, Perfil } from '@/types'

export function UsuariosAdmin() {
  const [usuarios, setUsuarios] = useState<Usuario[]>([])
  const [loading, setLoading] = useState(true)
  const [dialogOpen, setDialogOpen] = useState(false)
  const [usuarioEditando, setUsuarioEditando] = useState<Usuario | null>(null)
  const [login, setLogin] = useState('')
  const [perfil, setPerfil] = useState<Perfil>('GARCOM')

  const carregarUsuarios = async () => {
    await listarUsuarios().then(setUsuarios).finally(() => setLoading(false))
  }

  useEffect(() => { carregarUsuarios() }, [])

  const abrirNovo = () => {
    setUsuarioEditando(null)
    setLogin('')
    setPerfil('GARCOM')
    setDialogOpen(true)
  }

  const abrirEditar = (usuario: Usuario) => {
    setUsuarioEditando(usuario)
    setLogin(usuario.login)
    setPerfil(usuario.perfil)
    setDialogOpen(true)
  }

  const handleSalvar = async () => {
    if (usuarioEditando) {
      await atualizarUsuario(usuarioEditando.id, { login, perfil })
    } else {
      await criarUsuario({ login, perfil })
    }
    setDialogOpen(false)
    carregarUsuarios()
  }

  const handleExcluir = async (id: number) => {
    if (confirm('Tem certeza?')) {
      await excluirUsuario(id)
      carregarUsuarios()
    }
  }

  if (loading) return <div className="text-center py-8">Carregando usuários...</div>

  return (
    <div>
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold">Usuários</h1>
        <Button onClick={abrirNovo}>Novo Usuário</Button>
      </div>

      <Card>
        <CardContent className="p-0">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>ID</TableHead>
                <TableHead>Login</TableHead>
                <TableHead>Perfil</TableHead>
                <TableHead className="w-32">Ações</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {usuarios.map((usuario) => (
                <TableRow key={usuario.id}>
                  <TableCell>{usuario.id}</TableCell>
                  <TableCell>{usuario.login}</TableCell>
                  <TableCell>
                    <Badge variant={
                      usuario.perfil === 'ADMIN' ? 'destructive' :
                      usuario.perfil === 'CAIXA' ? 'default' :
                      usuario.perfil === 'COZINHA' ? 'warning' : 'secondary'
                    }>
                      {usuario.perfil}
                    </Badge>
                  </TableCell>
                  <TableCell>
                    <div className="flex gap-2">
                      <Button size="sm" variant="outline" onClick={() => abrirEditar(usuario)}>
                        Editar
                      </Button>
                      <Button size="sm" variant="destructive" onClick={() => handleExcluir(usuario.id)}>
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
            <DialogTitle>{usuarioEditando ? 'Editar Usuário' : 'Novo Usuário'}</DialogTitle>
          </DialogHeader>
          <div className="space-y-4 py-4">
            <div>
              <Label>Login</Label>
              <Input value={login} onChange={(e) => setLogin(e.target.value)} />
            </div>
            <div>
              <Label>Perfil</Label>
              <Select value={perfil} onChange={(e) => setPerfil(e.target.value as Perfil)}>
                <option value="GARCOM">Garçom</option>
                <option value="COZINHA">Cozinha</option>
                <option value="CAIXA">Caixa</option>
                <option value="ADMIN">Admin</option>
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
