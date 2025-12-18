import React from 'react';
import './Header.css';

const Header = () => {
    return (
        <header className="header">
            <div className="header-content">
                <h1 className="header-title">
                    <span className="header-icon">🏫</span>
                    Système de Gestion Éducative
                </h1>
                <p className="header-subtitle">
                    Spring Cloud Gateway - Microservices
                </p>
                <div className="header-info">
                    <span>API Gateway: http://localhost:8085</span>
                    <span>Eureka: http://localhost:8761</span>
                </div>
            </div>
        </header>
    );
};

export default Header;
