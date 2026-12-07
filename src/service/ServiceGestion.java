package service;

import DAO.DAOGestion;
import DAO.DaoException;
import entidades.Gestion;
import entidades.Unidad;

import java.util.ArrayList;

public class ServiceGestion {

    private DAOGestion daoGestion;

    public ServiceGestion(){
        daoGestion = new DAOGestion();
    }

    public Gestion consultarGestion(int id) throws ServiceException{
        Gestion gestion = null;
        try{
            gestion = daoGestion.consultar(id);
            //System.out.println("gestion id edificio: " + gestion.getIdEdificio());
            return gestion;
        } catch (DaoException e){
            throw new ServiceException(e.getMessage());
        }
    }

    public void insertarGestion(Gestion elemento) throws ServiceException{
        try{
            daoGestion.agregar(elemento);
        } catch (DaoException e){
            throw new ServiceException(e.getMessage());
        }
    }

    public void agregarGestion(Object[] data) throws ServiceException{
        try{
            Gestion gestion = new Gestion();
            gestion.setIdEdificio((Integer) data[0]);
            float expensasOrdinarias = (Float)data[1];
            float expensasExtraordinarias = (Float)data[2];
            float sueldoEmpleado = (Float)data[3];
            float gastosMantenimiento = (Float)data[4];

            float entradasEdificio = expensasOrdinarias + expensasExtraordinarias;
            gestion.setEntradas((float)entradasEdificio);

            float salidasEdificio = sueldoEmpleado + gastosMantenimiento;
            gestion.setSalidas((float) salidasEdificio);

            gestion.setExpensasOrdinarias(expensasOrdinarias);
            gestion.setExpensasExtraordinarias(expensasExtraordinarias);
            gestion.setSueldoEmpleado(sueldoEmpleado);
            gestion.setGastosMantenimiento(gastosMantenimiento);

            float liquidacionTotal = entradasEdificio - salidasEdificio;
            gestion.setLiquidacionExpensas((float) liquidacionTotal);

            //gestion.setLiquidacionExpensas((float)data[3]);
            daoGestion.agregar(gestion);
            //daoEdificio.agregar(edificio);
        }catch (DaoException e){
            throw new ServiceException(e.getMessage());
        }
    }

    public void modificarGestion(Object[] data) throws ServiceException{
        try{
            Gestion gestion = new Gestion();
            gestion.setIdEdificio((Integer) data[0]);
            float expensasOrdinarias = (Float)data[1];
            float expensasExtraordinarias = (Float)data[2];
            float sueldoEmpleado = (Float)data[3];
            float gastosMantenimiento = (Float)data[4];

            float entradasEdificio = expensasOrdinarias + expensasExtraordinarias;
            gestion.setEntradas((float)entradasEdificio);

            float salidasEdificio = sueldoEmpleado + gastosMantenimiento;
            gestion.setSalidas((float) salidasEdificio);

            gestion.setExpensasOrdinarias(expensasOrdinarias);
            gestion.setExpensasExtraordinarias(expensasExtraordinarias);
            gestion.setSueldoEmpleado(sueldoEmpleado);
            gestion.setGastosMantenimiento(gastosMantenimiento);

            float liquidacionTotal = entradasEdificio - salidasEdificio;
            gestion.setLiquidacionExpensas((float) liquidacionTotal);
            daoGestion.modificar(gestion);
        }catch (DaoException e){
            throw new ServiceException(e.getMessage());
        }
    }

    public void eliminar(int id) throws ServiceException{
        try{
            daoGestion.eliminar(id);
        }catch (DaoException e){
            throw new ServiceException("Error al eliminar la unidad: " + e);
        }
    }

    public ArrayList<Gestion> consultarTodo() throws ServiceException{
        ArrayList<Gestion> gestiones = new ArrayList<>();
        try{
            gestiones = daoGestion.consultarTodo();
            return gestiones;
        }catch (DaoException e){
            throw new ServiceException("Error al consultar todas las unidades: " + e);
        }
    }
}
