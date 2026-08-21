import { Mesa } from '@/types'
import { mockMesas } from '@/mocks/data'

const delay = (ms: number = 300) => new Promise(resolve => setTimeout(resolve, ms))

let mesas = [...mockMesas]

export async function listarMesas(): Promise<Mesa[]> {
  await delay()
  return [...mesas]
}

export async function buscarMesaPorId(id: number): Promise<Mesa> {
  await delay()
  const mesa = mesas.find(m => m.id === id)
  if (!mesa) throw new Error('Mesa não encontrada')
  return { ...mesa }
}

export async function criarMesa(mesa: Omit<Mesa, 'id'>): Promise<Mesa> {
  await delay()
  const nova = { ...mesa, id: Math.max(...mesas.map(m => m.id)) + 1 }
  mesas.push(nova)
  return { ...nova }
}

export async function atualizarMesa(id: number, dados: Partial<Mesa>): Promise<Mesa> {
  await delay()
  const index = mesas.findIndex(m => m.id === id)
  if (index === -1) throw new Error('Mesa não encontrada')
  mesas[index] = { ...mesas[index], ...dados }
  return { ...mesas[index] }
}

export async function excluirMesa(id: number): Promise<void> {
  await delay()
  mesas = mesas.filter(m => m.id !== id)
}
