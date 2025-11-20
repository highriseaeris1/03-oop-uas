package app.service;

import app.dao.TicketCategoryDAO;
import app.model.TicketCategory;
import java.util.List;

public class TicketCategoryService {
    private TicketCategoryDAO dao;

    public TicketCategoryService() {
        this.dao = new TicketCategoryDAO();
    }

    public List<TicketCategory> getByEvent(int eventId) {
        return dao.getCategoriesByEvent(eventId);
    }

    public boolean createCategory(TicketCategory cat) {
        if (cat.getHarga() < 0) return false;
        if (cat.getKuotaTotal() <= 0) return false;
        return dao.insert(cat);
    }

    public boolean updateCategory(TicketCategory cat) {
        if (cat.getHarga() < 0) return false;
        if (cat.getKuotaTotal() < cat.getKuotaTerjual()) return false; // Validasi integritas
        return dao.update(cat);
    }

    public boolean deleteCategory(int id) {
        return dao.delete(id);
    }
}