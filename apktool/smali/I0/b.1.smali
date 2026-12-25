.class public final LI0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm1/g;


# instance fields
.field public final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    packed-switch p2, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LI0/b;->a:Landroid/content/Context;

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LI0/b;->a:Landroid/content/Context;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(Ld1/L;)V
    .locals 9

    new-instance v7, Landroidx/media3/common/util/d;

    const-string v0, "EmojiCompatInitializer"

    const/4 v1, 0x2

    invoke-direct {v7, v0, v1}, Landroidx/media3/common/util/d;-><init>(Ljava/lang/String;I)V

    new-instance v8, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v6, Ljava/util/concurrent/LinkedBlockingDeque;

    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingDeque;-><init>()V

    const-wide/16 v3, 0xf

    const/4 v1, 0x0

    const/4 v2, 0x1

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    new-instance v0, Landroidx/media3/common/util/c;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p1, v8, v1}, Landroidx/media3/common/util/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v8, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public b(LI0/a;)Landroid/graphics/Typeface;
    .locals 5

    instance-of v0, p1, LI0/a;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, LI0/a;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    iget-boolean v0, p1, LI0/a;->d:Z

    if-nez v0, :cond_1

    iget-object v0, p1, LI0/a;->e:Landroid/graphics/Typeface;

    if-nez v0, :cond_1

    sget-object v0, LI0/G;->a:LI0/G;

    iget-object v1, p1, LI0/a;->f:Landroid/content/res/AssetManager;

    iget-object v2, p1, LI0/a;->g:Ljava/lang/String;

    iget-object v3, p1, LI0/a;->a:LI0/x;

    iget-object v4, p0, LI0/b;->a:Landroid/content/Context;

    invoke-virtual {v0, v1, v2, v4, v3}, LI0/G;->a(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LI0/x;)Landroid/graphics/Typeface;

    move-result-object v0

    iput-object v0, p1, LI0/a;->e:Landroid/graphics/Typeface;

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p1, LI0/a;->d:Z

    iget-object v1, p1, LI0/a;->e:Landroid/graphics/Typeface;

    :cond_2
    return-object v1
.end method
