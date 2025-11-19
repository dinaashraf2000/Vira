@Service
public class VehicleService {

    // لحقن EntityManager للوصول إلى جلسة Hibernate
    @PersistenceContext
    private EntityManager entityManager;

    // لحقن الـ Repository لإجراء الاستعلام الفعلي
    @Autowired
    private VehicleRepository vehicleRepository;

    /**
     * جلب جميع المركبات المتاحة للمستأجر الحالي فقط.
     */
    public List<Vehicle> findVehiclesForCurrentTenant() {

        // 1. جلب معرّف المستأجر من السياق
        String currentTenantId = TenantContext.getCurrentTenantId();

        // 2. الوصول لجلسة Hibernate
        Session session = entityManager.unwrap(Session.class);

        // متغير لحفظ الفلتر المُمكّن (للتنظيف في finally)
        Filter filter = null;

        try {
            // 3. تفعيل فلتر قاعدة البيانات وتمرير القيمة
            filter = session.enableFilter("tenantFilter")
                    .setParameter("tenantId", currentTenantId)
                    .validate();

            // 4. استدعاء عملية JPA طبيعية (ستطبق التصفية تلقائيًا)
            List<Vehicle> vehicles = vehicleRepository.findAll();

            return vehicles;

        } finally {
            // 5. التنظيف: تعطيل الفلتر عند الانتهاء (مهم جداً)
            if (filter != null) {
                session.disableFilter("tenantFilter");
            }
        }
    }

    // ... دوال خدمة أخرى
}