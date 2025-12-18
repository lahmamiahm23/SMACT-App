import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import Dashboard from './pages/Dashboard';
import EtudiantsPage from './pages/EtudiantsPage';
import CoursPage from './pages/CoursPage';
import InscriptionsPage from './pages/InscriptionsPage';
import './App.css';

function App() {
    const [sidebarOpen, setSidebarOpen] = useState(false);

    return (
        <Router>
            <div className="App">
                {/* Navigation Bar */}
                <nav className="navbar">
                    <div className="nav-container">
                        <button
                            className="menu-btn"
                            onClick={() => setSidebarOpen(!sidebarOpen)}
                        >
                            ☰
                        </button>

                        <div className="nav-brand">
                            <span className="nav-icon">🏫</span>
                            <h1>Système de Gestion Éducative</h1>
                        </div>

                        <div className="nav-links">
                            <Link to="/" className="nav-link">Tableau de Bord</Link>
                            <Link to="/etudiants" className="nav-link">Étudiants</Link>
                            <Link to="/cours" className="nav-link">Cours</Link>
                            <Link to="/inscriptions" className="nav-link">Inscriptions</Link>
                        </div>
                    </div>
                </nav>

                {/* Sidebar */}
                {sidebarOpen && (
                    <div className="sidebar-overlay" onClick={() => setSidebarOpen(false)}>
                        <div className="sidebar" onClick={(e) => e.stopPropagation()}>
                            <div className="sidebar-header">
                                <h3>Menu</h3>
                                <button
                                    className="close-btn"
                                    onClick={() => setSidebarOpen(false)}
                                >
                                    ×
                                </button>
                            </div>

                            <div className="sidebar-links">
                                <Link
                                    to="/"
                                    className="sidebar-link"
                                    onClick={() => setSidebarOpen(false)}
                                >
                                    📊 Tableau de Bord
                                </Link>
                                <Link
                                    to="/etudiants"
                                    className="sidebar-link"
                                    onClick={() => setSidebarOpen(false)}
                                >
                                    👨‍🎓 Étudiants
                                </Link>
                                <Link
                                    to="/cours"
                                    className="sidebar-link"
                                    onClick={() => setSidebarOpen(false)}
                                >
                                    📚 Cours
                                </Link>
                                <Link
                                    to="/inscriptions"
                                    className="sidebar-link"
                                    onClick={() => setSidebarOpen(false)}
                                >
                                    📝 Inscriptions
                                </Link>
                            </div>

                            <div className="sidebar-footer">
                                <p>API Gateway: localhost:8085</p>
                                <p>Eureka: localhost:8761</p>
                            </div>
                        </div>
                    </div>
                )}

                {/* Main Content */}
                <main className="main-content">
                    <Routes>
                        <Route path="/" element={<Dashboard />} />
                        <Route path="/etudiants" element={<EtudiantsPage />} />
                        <Route path="/cours" element={<CoursPage />} />
                        <Route path="/inscriptions" element={<InscriptionsPage />} />
                    </Routes>
                </main>

                {/* Footer */}
                <footer className="footer">
                    <div className="footer-content">
                        <p>Spring Cloud Microservices - API Gateway & Frontend React</p>
                        <div className="footer-links">
                            <a href="http://localhost:8761" target="_blank" rel="noopener noreferrer">
                                Eureka Dashboard
                            </a>
                            <span>•</span>
                            <a href="http://localhost:8085/actuator" target="_blank" rel="noopener noreferrer">
                                Gateway Actuator
                            </a>
                        </div>
                    </div>
                </footer>
            </div>
        </Router>
    );
}

export default App;
