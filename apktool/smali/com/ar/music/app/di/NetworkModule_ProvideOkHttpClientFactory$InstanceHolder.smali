.class final Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory$InstanceHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "InstanceHolder"
.end annotation


# static fields
.field private static final INSTANCE:Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;

    invoke-direct {v0}, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;-><init>()V

    sput-object v0, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory$InstanceHolder;->INSTANCE:Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static bridge synthetic a()Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;
    .locals 1

    sget-object v0, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory$InstanceHolder;->INSTANCE:Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;

    return-object v0
.end method
