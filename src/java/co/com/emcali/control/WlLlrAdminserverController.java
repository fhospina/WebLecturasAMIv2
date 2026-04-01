package co.com.emcali.control;

import co.com.emcali.modelo.WlLlrAdminserver;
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

@Named("wlLlrAdminserverController")
@SessionScoped
public class WlLlrAdminserverController implements Serializable {

    @EJB
    private co.com.emcali.control.WlLlrAdminserverFacade ejbFacade;
    private List<WlLlrAdminserver> items = null;
    private WlLlrAdminserver selected;

    public WlLlrAdminserverController() {
    }

    public WlLlrAdminserver getSelected() {
        return selected;
    }

    public void setSelected(WlLlrAdminserver selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private WlLlrAdminserverFacade getFacade() {
        return ejbFacade;
    }

    public WlLlrAdminserver prepareCreate() {
        selected = new WlLlrAdminserver();
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundlepr1").getString("WlLlrAdminserverCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundlepr1").getString("WlLlrAdminserverUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundlepr1").getString("WlLlrAdminserverDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<WlLlrAdminserver> getItems() {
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
                    JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundlepr1").getString("PersistenceErrorOccured"));
                }
            } catch (Exception ex) {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundlepr1").getString("PersistenceErrorOccured"));
            }
        }
    }

    public WlLlrAdminserver getWlLlrAdminserver(java.lang.String id) {
        return getFacade().find(id);
    }

    public List<WlLlrAdminserver> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<WlLlrAdminserver> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = WlLlrAdminserver.class)
    public static class WlLlrAdminserverControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            WlLlrAdminserverController controller = (WlLlrAdminserverController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "wlLlrAdminserverController");
            return controller.getWlLlrAdminserver(getKey(value));
        }

        java.lang.String getKey(String value) {
            java.lang.String key;
            key = value;
            return key;
        }

        String getStringKey(java.lang.String value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value);
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof WlLlrAdminserver) {
                WlLlrAdminserver o = (WlLlrAdminserver) object;
                return getStringKey(o.getXidstr());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), WlLlrAdminserver.class.getName()});
                return null;
            }
        }

    }

}
