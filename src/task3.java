import java.util.ArrayList;
import java.util.List;


interface DataMediator {
    void notify(Object sender, String event);
}

abstract class BaseComponent {
    protected DataMediator mediator;

    public void setMediator(DataMediator mediator) {
        this.mediator = mediator;
    }
}

class UserService extends BaseComponent {
    public void updateProfile(String username) {
        System.out.println("[DB] Оновлюємо профіль користувача: " + username);
        mediator.notify(this, "user_updated");
    }
}

class CacheService extends BaseComponent {
    public void invalidateCache() {
        System.out.println("[Redis] Очищаємо застарілий кеш користувача...");
    }
}

class MessageQueueService extends BaseComponent {
    public void publishEvent() {
        System.out.println("[RabbitMQ] Відправляємо подію 'USER_CHANGED' для інших сервісів...");
    }
}


class SyncMediator implements DataMediator {
    private UserService userService;
    private CacheService cacheService;
    private MessageQueueService queueService;

    public SyncMediator(UserService us, CacheService cs, MessageQueueService mqs) {
        this.userService = us;
        this.cacheService = cs;
        this.queueService = mqs;

        this.userService.setMediator(this);
    }

    @Override
    public void notify(Object sender, String event) {
        if (event.equals("user_updated")) {
            System.out.println("Mediator: отримано подію 'user_updated'. Запускаю синхронізацію...");
            cacheService.invalidateCache();
            queueService.publishEvent();
        }
    }
}

public class BackendSystem {
    public static void main(String[] args) {
        UserService userSrv = new UserService();
        CacheService cacheSrv = new CacheService();
        MessageQueueService queueSrv = new MessageQueueService();

        new SyncMediator(userSrv, cacheSrv, queueSrv);

        userSrv.updateProfile("john_doe");
    }
}
