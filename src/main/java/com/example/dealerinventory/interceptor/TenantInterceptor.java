package com.example.dealerinventory.interceptor;

import com.example.dealerinventory.context.TenantContext;
import org.hibernate.EmptyInterceptor;
import org.hibernate.Session; // لم نعد نحتاجها
import org.hibernate.Transaction;
import org.springframework.stereotype.Component;

/**
 * مُعترِض Hibernate لتطبيق فلتر المستأجرين (Multitenancy).
 * سيتم استخدام هذا المعترض كـ Hibernate Interceptor لـ **تعديل الكيانات عند الحفظ** (في حال احتجنا لذلك).
 * **ملاحظة هامة:** إزالة محاولة الوصول إلى الجلسة في afterTransactionBegin لمنع خطأ "Could not obtain transaction-synchronized Session".
 */
@Component
public class TenantInterceptor extends EmptyInterceptor {

    private static final String TENANT_FILTER = "tenantFilter";
    private static final String TENANT_PARAM = "tenantId";

    // 🚨🚨🚨 تم إزالة هذا الكود الذي يسبب التعارض والخطأ 🚨🚨🚨
    /*
    @Override
    public void afterTransactionBegin(Transaction tx) {
        String tenantId = TenantContext.getTenantId();

        if (tenantId != null) {
            Session session = tx.session();
            if (session != null) {
                session.enableFilter(TENANT_FILTER)
                       .setParameter(TENANT_PARAM, tenantId)
                       .validate();
            }
        }
    }
    */

    // سنعتمد على TenantFilterService لتطبيق الفلتر يدوياً بدلاً من ذلك،
    // أو نستخدم هذا المعترض لتعديل خاصية tenantId عند الحفظ (onSave)

    /*
    @Override
    public boolean onSave(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
        if (entity instanceof TenantAware) {
            // منطق إضافة Tenant ID عند الحفظ
        }
        return super.onSave(entity, id, state, propertyNames, types);
    }
    */

    // ترك الدالة بعد اكتمال المعاملة فارغة (أو إزالتها)
    @Override
    public void afterTransactionCompletion(Transaction tx) {
        // ... لا حاجة للتنظيف هنا إذا كنا نعتمد على TenantFilterService
    }
}