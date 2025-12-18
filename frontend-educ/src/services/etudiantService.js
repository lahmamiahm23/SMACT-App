import api from './api';

export const etudiantService = {
    // Récupérer tous les étudiants
    getAllEtudiants: async () => {
        try {
            const response = await api.get('/api/etudiant/all');
            return response.data;
        } catch (error) {
            console.error('Erreur lors de la récupération des étudiants:', error);
            return []; // Retourner un tableau vide en cas d'erreur
        }
    },

    // Récupérer un étudiant par ID
    getEtudiantById: async (id) => {
        try {
            const response = await api.get(`/api/etudiant/${id}`);
            return response.data;
        } catch (error) {
            console.error(`Erreur lors de la récupération de l'étudiant ${id}:`, error);
            return null;
        }
    },

    // Créer un nouvel étudiant
    createEtudiant: async (etudiantData) => {
        try {
            const response = await api.post('/api/etudiant/create', etudiantData);
            return response.data;
        } catch (error) {
            console.error('Erreur lors de la création de l\'étudiant:', error);
            throw error;
        }
    }
};
