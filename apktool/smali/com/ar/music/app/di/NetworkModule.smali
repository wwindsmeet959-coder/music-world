.class public final Lcom/ar/music/app/di/NetworkModule;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/ar/music/app/di/NetworkModule;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ar/music/app/di/NetworkModule;

    invoke-direct {v0}, Lcom/ar/music/app/di/NetworkModule;-><init>()V

    sput-object v0, Lcom/ar/music/app/di/NetworkModule;->INSTANCE:Lcom/ar/music/app/di/NetworkModule;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final provideOkHttpClient()Lh3/s;
    .locals 4

    new-instance v0, Lh3/r;

    invoke-direct {v0}, Lh3/r;-><init>()V

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-string v2, "unit"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-wide/16 v2, 0x14

    invoke-static {v2, v3, v1}, Li3/b;->b(JLjava/util/concurrent/TimeUnit;)I

    move-result v2

    iput v2, v0, Lh3/r;->s:I

    const-wide/16 v2, 0x5a

    invoke-static {v2, v3, v1}, Li3/b;->b(JLjava/util/concurrent/TimeUnit;)I

    move-result v2

    iput v2, v0, Lh3/r;->t:I

    const-wide/16 v2, 0x1e

    invoke-static {v2, v3, v1}, Li3/b;->b(JLjava/util/concurrent/TimeUnit;)I

    move-result v2

    iput v2, v0, Lh3/r;->u:I

    const-wide/16 v2, 0x0

    invoke-static {v2, v3, v1}, Li3/b;->b(JLjava/util/concurrent/TimeUnit;)I

    move-result v1

    iput v1, v0, Lh3/r;->r:I

    const/4 v1, 0x1

    iput-boolean v1, v0, Lh3/r;->f:Z

    new-instance v1, Lh3/s;

    invoke-direct {v1, v0}, Lh3/s;-><init>(Lh3/r;)V

    return-object v1
.end method
