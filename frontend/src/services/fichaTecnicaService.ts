import { FichaTecnica } from '@/types'
import { mockFichasTecnicas } from '@/mocks/data'

const delay = (ms: number = 300) => new Promise(resolve => setTimeout(resolve, ms))

let fichas = [...mockFichasTecnicas]

export async function listarFichasTecnicas(): Promise<FichaTecnica[]> {
  await delay()
  return [...fichas]
}

export async function buscarFichaTecnicaPorId(id: number): Promise<FichaTecnica> {
  await delay()
  const ficha = fichas.find(f => f.id === id)
  if (!ficha) throw new Error('Ficha técnica não encontrada')
  return { ...ficha }
}

export async function criarFichaTecnica(ficha: Omit<FichaTecnica, 'id'>): Promise<FichaTecnica> {
  await delay()
  const nova = { ...ficha, id: Math.max(...fichas.map(f => f.id)) + 1 }
  fichas.push(nova)
  return { ...nova }
}

export async function atualizarFichaTecnica(id: number, dados: Partial<FichaTecnica>): Promise<FichaTecnica> {
  await delay()
  const index = fichas.findIndex(f => f.id === id)
  if (index === -1) throw new Error('Ficha técnica não encontrada')
  fichas[index] = { ...fichas[index], ...dados }
  return { ...fichas[index] }
}

export async function excluirFichaTecnica(id: number): Promise<void> {
  await delay()
  fichas = fichas.filter(f => f.id !== id)
}
