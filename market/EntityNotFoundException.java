package shop;

public class EntityNotFoundException extends ShopException {
    private static final long serialVersionUID = 3L;

    private final String entityName;
    private final transient Object entityId;

    public EntityNotFoundException(String entityName, Object entityId) {
        super(entityName + " з ідентифікатором " + entityId + " не знайдено");
        this.entityName = entityName;
        this.entityId = entityId;
    }

    public String getEntityName() {
        return entityName;
    }

    public Object getEntityId() {
        return entityId;
    }
}
