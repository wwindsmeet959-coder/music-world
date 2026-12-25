.class public final Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory$InstanceHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lo2/c;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static create()Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;
    .locals 1

    invoke-static {}, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory$InstanceHolder;->a()Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;

    move-result-object v0

    return-object v0
.end method

.method public static provideOkHttpClient()Lh3/s;
    .locals 1

    sget-object v0, Lcom/ar/music/app/di/NetworkModule;->INSTANCE:Lcom/ar/music/app/di/NetworkModule;

    invoke-virtual {v0}, Lcom/ar/music/app/di/NetworkModule;->provideOkHttpClient()Lh3/s;

    move-result-object v0

    invoke-static {v0}, Ld1/L;->f(Ljava/lang/Object;)V

    return-object v0
.end method


# virtual methods
.method public get()Lh3/s;
    .locals 1

    .line 2
    invoke-static {}, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;->provideOkHttpClient()Lh3/s;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;->get()Lh3/s;

    move-result-object v0

    return-object v0
.end method
