import { useState } from "react";
import axios from "axios";
import 'bootstrap/dist/css/bootstrap.min.css';

function App() {
    const [ruc, setRuc] = useState("");
    const [cedula, setCedula] = useState("");
    const [placa, setPlaca] = useState("");
    const [persona, setPersona] = useState(null);
    const [vehiculo, setVehiculo] = useState(null);
    const [licencia, setLicencia] = useState(null);

    const consultarSRI = async () => {
        try {
            const res = await axios.get(`http://localhost:8080/api/sri/verificar/${ruc}`);
            setPersona(res.data);
        } catch (err) {
            alert("RUC no existe o error en SRI");
        }
    };

    const consultarVehiculo = async () => {
        try {
            const res = await axios.get(`http://localhost:8080/api/vehiculo/${placa}`);
            setVehiculo(res.data);
        } catch (err) {
            alert("Error al consultar vehículo");
        }
    };

    const consultarLicencia = async () => {
        try {
            const res = await axios.get(`http://localhost:8080/api/licencia/${cedula}/${placa}`);
            setLicencia(res.data);
        } catch (err) {
            alert("Error al consultar licencia");
        }
    };

    return (
        <div className="container mt-4">
            <h1 className="mb-4 text-center text-primary">Consulta SRI y ANT</h1>

            {/* SRI */}
            <div className="card mb-3 border-primary">
                <div className="card-header bg-primary text-white">Contribuyente SRI</div>
                <div className="card-body">
                    <input
                        className="form-control mb-2"
                        placeholder="RUC"
                        value={ruc}
                        onChange={e => setRuc(e.target.value)}
                    />
                    <button className="btn btn-primary mb-2" onClick={consultarSRI}>Consultar</button>
                    {persona && <pre className="alert alert-info">{JSON.stringify(persona, null, 2)}</pre>}
                </div>
            </div>

            {/* Vehículo */}
            <div className="card mb-3 border-success">
                <div className="card-header bg-success text-white">Vehículo</div>
                <div className="card-body">
                    <input
                        className="form-control mb-2"
                        placeholder="Placa"
                        value={placa}
                        onChange={e => setPlaca(e.target.value)}
                    />
                    <button className="btn btn-success mb-2" onClick={consultarVehiculo}>Consultar</button>
                    {vehiculo && <pre className="alert alert-success">{JSON.stringify(vehiculo, null, 2)}</pre>}
                </div>
            </div>

            {/* Licencia */}
            <div className="card mb-3 border-warning">
                <div className="card-header bg-warning text-dark">Licencia de Conducir</div>
                <div className="card-body">
                    <input
                        className="form-control mb-2"
                        placeholder="Cédula"
                        value={cedula}
                        onChange={e => setCedula(e.target.value)}
                    />
                    <button className="btn btn-warning mb-2" onClick={consultarLicencia}>Consultar</button>
                    {licencia && <pre className="alert alert-warning">{licencia}</pre>}
                </div>
            </div>

            {/* Footer */}
            <footer className="mt-5 text-center text-muted">
                Realizado por Unidevs: Ricardo Herrera, Daniel Sierra y Pablo Vargas
            </footer>
        </div>
    );
}

export default App;
