import { Usuario } from '@/types'
import { mockUsuarios } from '@/mocks/data'

const delay = (ms: number = 300) => new Promise(resolve => setTimeout(resolve, ms))

let usuarios = [...mockUsuarios]

export async function listarUsuarios(): Promise<Usuario[]> {
  await delay()
  return [...usuarios]
}

export async function buscarUsuarioPorId(id: number): Promise<Usuario> {
  await delay()
  const usuario = usuarios.find(u => u.id === id)
  if (!usuario) throw new Error('Usuário não encontrado')
  return { ...usuario }
}

export async function criarUsuario(usuario: Omit<Usuario, 'id'>): Promise<Usuario> {
  await delay()
  const novo = { ...usuario, id: Math.max(...usuarios.map(u => u.id)) + 1 }
  usuarios.push(novo)
  return { ...novo }
}

export async function atualizarUsuario(id: number, dados: Partial<Usuario>): Promise<Usuario> {
  await delay()
  const index = usuarios.findIndex(u => u.id === id)
  if (index === -1) throw new Error('Usuário não encontrado')
  usuarios[index] = { ...usuarios[index], ...dados }
  return { ...usuarios[index] }
}

export async function excluirUsuario(id: number): Promise<void> {
  await delay()
  usuarios = usuarios.filter(u => u.id !== id)
}
