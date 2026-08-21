import { create } from 'zustand'
import { Perfil } from '@/types'

interface PerfilState {
  perfilAtivo: Perfil
  setPerfil: (perfil: Perfil) => void
}

export const usePerfilStore = create<PerfilState>((set) => ({
  perfilAtivo: 'ADMIN',
  setPerfil: (perfil) => set({ perfilAtivo: perfil }),
}))
