package co.com.emcali.control;

import co.com.emcali.modelo.Meteraccts;
import co.com.emcali.control.util.JsfUtil;
import co.com.emcali.control.util.JsfUtil.PersistAction;

import java.io.Serializable;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@Named("meteracctsController")
@SessionScoped
public class MeteracctsController implements Serializable {

    @EJB
    private co.com.emcali.control.MeteracctsFacade ejbFacade;
    private List<Meteraccts> items = null;
    private Meteraccts selected;

    public MeteracctsController() {
    }

    public Meteraccts getSelected() {
        return selected;
    }

    public void setSelected(Meteraccts selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
        selected.setMeteracctsPK(new co.com.emcali.modelo.MeteracctsPK());
    }

    private MeteracctsFacade getFacade() {
        return ejbFacade;
    }

    public Meteraccts prepareCreate() {
        selected = new Meteraccts();
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/BundlemA").getString("MeteracctsCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/BundlemA").getString("MeteracctsUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/BundlemA").getString("MeteracctsDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<Meteraccts> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
    }

    private void persist(PersistAction persistAction, String successMessage) {
        if (selected != null) {
            setEmbeddableKeys();
            try {
                if (persistAction != PersistAction.DELETE) {
                    getFacade().edit(selected);
                } else {
                    getFacade().remove(selected);
                }
                JsfUtil.addSuccessMessage(successMessage);
            } catch (EJBException ex) {
                String msg = "";
                Throwable cause = ex.getCause();
                if (cause != null) {
                    msg = cause.getLocalizedMessage();
                }
                if (msg.length() > 0) {
                    JsfUtil.addErrorMessage(msg);
                } else {
                    JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/BundlemA").getString("PersistenceErrorOccured"));
                }
            } catch (Exception ex) {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/BundlemA").getString("PersistenceErrorOccured"));
            }
        }
    }

    public Meteraccts getMeteraccts(co.com.emcali.modelo.MeteracctsPK id) {
        return getFacade().find(id);
    }

    public List<Meteraccts> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<Meteraccts> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = Meteraccts.class)
    public static class MeteracctsControllerConverter implements Converter {

        private static final String SEPARATOR = "#";
        private static final String SEPARATOR_ESCAPED = "\\#";

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            MeteracctsController controller = (MeteracctsController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "meteracctsController");
            return controller.getMeteraccts(getKey(value));
        }

        co.com.emcali.modelo.MeteracctsPK getKey(String value) {
            co.com.emcali.modelo.MeteracctsPK key;
            String values[] = value.split(SEPARATOR_ESCAPED);
            key = new co.com.emcali.modelo.MeteracctsPK();
            key.setSerialnumber(Long.parseLong(values[0]));
            key.setSerialport(Short.parseShort(values[1]));
            return key;
        }

        String getStringKey(co.com.emcali.modelo.MeteracctsPK value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value.getSerialnumber());
            sb.append(SEPARATOR);
            sb.append(value.getSerialport());
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof Meteraccts) {
                Meteraccts o = (Meteraccts) object;
                return getStringKey(o.getMeteracctsPK());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), Meteraccts.class.getName()});
                return null;
            }
        }

    }

}
