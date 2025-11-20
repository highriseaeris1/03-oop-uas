package app.service;

import app.dao.LaporanDAO;
import app.model.LaporanItem;
import java.util.List;

public class LaporanService {
    
    private LaporanDAO dao;

    public LaporanService() {
        this.dao = new LaporanDAO();
    }

    public List<LaporanItem> getLaporanPenjualan(int eventId) {
        return dao.getLaporanByEvent(eventId);
    }
}