import React from 'react';
import './DataTable.css';

const DataTable = ({ data, columns, title, emptyMessage = "Aucune donnée disponible" }) => {
    if (!data || data.length === 0) {
        return (
            <div className="data-table-container">
                {title && <h3 className="table-title">{title}</h3>}
                <div className="empty-table">
                    <p>{emptyMessage}</p>
                </div>
            </div>
        );
    }

    return (
        <div className="data-table-container">
            {title && <h3 className="table-title">{title}</h3>}
            <div className="table-responsive">
                <table className="data-table">
                    <thead>
                    <tr>
                        {columns.map((column, index) => (
                            <th key={index}>{column.label}</th>
                        ))}
                    </tr>
                    </thead>
                    <tbody>
                    {data.map((row, rowIndex) => (
                        <tr key={rowIndex}>
                            {columns.map((column, colIndex) => (
                                <td key={colIndex}>
                                    {column.render ? column.render(row[column.key], row) : row[column.key]}
                                </td>
                            ))}
                        </tr>
                    ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default DataTable;
