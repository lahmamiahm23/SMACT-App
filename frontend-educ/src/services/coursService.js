import api from './api';

export const coursService = {
    // Récupérer tous les cours
    getAllCours: async () => {
        try {
            const response = await api.get('/api/cours/all');
            return response.data;
        } catch (error) {
            console.error('Erreur lors de la récupération des cours:', error);
            return [];
        }
    },

    // Récupérer un cours par ID
    getCoursById: async (id) => {
        try {
            const response = await api.get(`/api/cours/${id}`);
            return response.data;
        } catch (error) {
            console.error(`Erreur lors de la récupération du cours ${id}:`, error);
            return null;
        }
    },

    // Créer un nouveau cours
    createCours: async (coursData) => {
        try {
            const response = await api.post('/api/cours/create', coursData);
            return response.data;
        } catch (error) {
            console.error('Erreur lors de la création du cours:', error);
            throw error;
        }
    }
};
