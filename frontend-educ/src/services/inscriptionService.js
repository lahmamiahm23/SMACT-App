import api from './api';

export const inscriptionService = {
    // Récupérer toutes les inscriptions
    getAllInscriptions: async () => {
        try {
            const response = await api.get('/api/inscription/all');
            return response.data;
        } catch (error) {
            console.error('Erreur lors de la récupération des inscriptions:', error);
            return [];
        }
    },

    // Récupérer une inscription par ID
    getInscriptionById: async (id) => {
        try {
            const response = await api.get(`/api/inscription/${id}`);
            return response.data;
        } catch (error) {
            console.error(`Erreur lors de la récupération de l'inscription ${id}:`, error);
            return null;
        }
    },

    // Créer une nouvelle inscription
    createInscription: async (inscriptionData) => {
        try {
            const response = await api.post('/api/inscription', inscriptionData);
            return response.data;
        } catch (error) {
            console.error('Erreur lors de la création de l\'inscription:', error);
            throw error;
        }
    },

    // Récupérer tous les étudiants d'un cours
    getEtudiantsByCours: async (coursId) => {
        try {
            const response = await api.get(`/api/inscription/etudiant/${coursId}`);
            return response.data;
        } catch (error) {
            console.error(`Erreur lors de la récupération des étudiants du cours ${coursId}:`, error);
            return [];
        }
    },

    // Récupérer tous les cours d'un étudiant
    getCoursByEtudiant: async (etudiantId) => {
        try {
            const response = await api.get(`/api/inscription/cours/${etudiantId}`);
            return response.data;
        } catch (error) {
            console.error(`Erreur lors de la récupération des cours de l'étudiant ${etudiantId}:`, error);
            return [];
        }
    }
};
