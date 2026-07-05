package bll;

import dao.CreditoDAO;
import dao.PagoCreditoDAO;
import dto.CreditoDTO;
import dto.PagoCreditoDTO;

public class CreditoBLL {

    CreditoDAO creditoDAO = new CreditoDAO();
    PagoCreditoDAO pagoDAO = new PagoCreditoDAO();

    public boolean crearCredito(CreditoDTO c) {

        if (c.getSaldo() <= 0) return false;

        return creditoDAO.crearCredito(c);
    }

    public boolean pagarCredito(PagoCreditoDTO p) {

        if (p.getMonto() <= 0) return false;

        return pagoDAO.insertarPago(p); // Adjusted to match DAO method name
    }

    public java.util.List<CreditoDTO> listarCreditos() {
        return creditoDAO.listarCreditos();
    }
}
