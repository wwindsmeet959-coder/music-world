.class public abstract Landroid/support/v4/media/session/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Li0/f;

.field public static b:Li0/f;

.field public static c:Li0/f;

.field public static d:Li0/f;

.field public static e:Li0/f;

.field public static f:Li0/f;

.field public static g:Li0/f;

.field public static h:Li0/f;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    return-void
.end method

.method public static A(III)V
    .locals 1

    if-ltz p0, :cond_1

    if-lt p1, p0, :cond_1

    if-le p1, p2, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    if-ltz p0, :cond_4

    if-gt p0, p2, :cond_4

    if-ltz p1, :cond_3

    if-le p1, p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {p1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "end index (%s) must not be less than start index (%s)"

    invoke-static {p1, p0}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_3
    :goto_1
    const-string p0, "end index"

    invoke-static {p1, p2, p0}, Landroid/support/v4/media/session/b;->u(IILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_4
    const-string p1, "start index"

    invoke-static {p0, p2, p1}, Landroid/support/v4/media/session/b;->u(IILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_2
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static B(Ljava/lang/String;Z)V
    .locals 0

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    .locals 0

    if-eqz p0, :cond_1

    if-nez p1, :cond_0

    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p1, p0}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static D(Landroid/os/Looper;)Landroid/os/Handler;
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    invoke-static {p0}, LV0/a;->b(Landroid/os/Looper;)Landroid/os/Handler;

    move-result-object p0

    return-object p0

    :cond_0
    :try_start_0
    const-class v0, Landroid/os/Handler;

    const-class v1, Landroid/os/Looper;

    const-class v2, Landroid/os/Handler$Callback;

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    filled-new-array {v1, v2, v3}, [Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v2, 0x0

    filled-new-array {p0, v2, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    goto :goto_1

    :catch_3
    move-exception v0

    goto :goto_1

    :goto_0
    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    instance-of v0, p0, Ljava/lang/RuntimeException;

    if-nez v0, :cond_2

    instance-of v0, p0, Ljava/lang/Error;

    if-eqz v0, :cond_1

    check-cast p0, Ljava/lang/Error;

    throw p0

    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    check-cast p0, Ljava/lang/RuntimeException;

    throw p0

    :goto_1
    const-string v1, "HandlerCompat"

    const-string v2, "Unable to invoke Handler(Looper, Callback, boolean) constructor"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-object v0
.end method

.method public static final F(Lu3/o;Lu3/z;)V
    .locals 3

    :try_start_0
    invoke-virtual {p0, p1}, Lu3/o;->f(Lu3/z;)Ljava/util/List;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu3/z;

    :try_start_1
    invoke-virtual {p0, v1}, Lu3/o;->g(Lu3/z;)Lu3/n;

    move-result-object v2

    iget-boolean v2, v2, Lu3/n;->b:Z

    if-eqz v2, :cond_1

    invoke-static {p0, v1}, Landroid/support/v4/media/session/b;->F(Lu3/o;Lu3/z;)V

    goto :goto_1

    :catch_0
    move-exception v1

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {p0, v1}, Lu3/o;->c(Lu3/z;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :goto_2
    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_2
    if-nez v0, :cond_3

    return-void

    :cond_3
    throw v0

    :catch_1
    return-void
.end method

.method public static final G(J)J
    .locals 2

    const/4 v0, 0x1

    shl-long/2addr p0, v0

    const-wide/16 v0, 0x1

    add-long/2addr p0, v0

    sget v0, LO2/a;->g:I

    sget v0, LO2/b;->a:I

    return-wide p0
.end method

.method public static final H(J)J
    .locals 7

    const-wide v0, -0x431bde82d7aL

    cmp-long v0, v0, p0

    if-gtz v0, :cond_0

    const-wide v0, 0x431bde82d7bL

    cmp-long v0, p0, v0

    if-gez v0, :cond_0

    const v0, 0xf4240

    int-to-long v0, v0

    mul-long/2addr p0, v0

    const/4 v0, 0x1

    shl-long/2addr p0, v0

    sget v0, LO2/a;->g:I

    sget v0, LO2/b;->a:I

    goto :goto_0

    :cond_0
    const-wide v3, -0x3fffffffffffffffL    # -2.0000000000000004

    const-wide v5, 0x3fffffffffffffffL    # 1.9999999999999998

    move-wide v1, p0

    invoke-static/range {v1 .. v6}, LE1/b;->D(JJJ)J

    move-result-wide p0

    invoke-static {p0, p1}, Landroid/support/v4/media/session/b;->G(J)J

    move-result-wide p0

    :goto_0
    return-wide p0
.end method

.method public static final I(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final J(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final L(Lkotlinx/serialization/descriptors/SerialDescriptor;)LL2/b;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p0, Lb3/b;

    if-eqz v0, :cond_0

    check-cast p0, Lb3/b;

    const/4 v0, 0x0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    instance-of v0, p0, Ld3/V;

    if-eqz v0, :cond_1

    check-cast p0, Ld3/V;

    iget-object p0, p0, Ld3/V;->a:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-static {p0}, Landroid/support/v4/media/session/b;->L(Lkotlinx/serialization/descriptors/SerialDescriptor;)LL2/b;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public static final M()Li0/f;
    .locals 12

    sget-object v0, Landroid/support/v4/media/session/b;->a:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Check"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, LE2/z;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LE2/z;-><init>(IZ)V

    const/high16 v3, 0x41100000    # 9.0f

    const v11, 0x41815c29    # 16.17f

    invoke-virtual {v2, v3, v11}, LE2/z;->m(FF)V

    const v4, 0x40b0f5c3    # 5.53f

    const v5, 0x414b3333    # 12.7f

    invoke-virtual {v2, v4, v5}, LE2/z;->k(FF)V

    const v7, -0x407d70a4    # -1.02f

    const v8, -0x413851ec    # -0.39f

    const v5, -0x413851ec    # -0.39f

    const v6, -0x413851ec    # -0.39f

    const v9, -0x404b851f    # -1.41f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x413851ec    # -0.39f

    const v8, 0x3f828f5c    # 1.02f

    const v6, 0x3ec7ae14    # 0.39f

    const/4 v9, 0x0

    const v10, 0x3fb47ae1    # 1.41f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x4085c28f    # 4.18f

    invoke-virtual {v2, v4, v4}, LE2/z;->l(FF)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x41a251ec    # 20.29f

    const v5, 0x40f6b852    # 7.71f

    invoke-virtual {v2, v4, v5}, LE2/z;->k(FF)V

    const v7, 0x3ec7ae14    # 0.39f

    const v8, -0x407d70a4    # -1.02f

    const v5, 0x3ec7ae14    # 0.39f

    const v6, -0x413851ec    # -0.39f

    const/4 v9, 0x0

    const v10, -0x404b851f    # -1.41f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x407d70a4    # -1.02f

    const v8, -0x413851ec    # -0.39f

    const v5, -0x413851ec    # -0.39f

    const v9, -0x404b851f    # -1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Landroid/support/v4/media/session/b;->a:Li0/f;

    return-object v0
.end method

.method public static N(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    .locals 2

    invoke-interface {p0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    :goto_0
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    return-object p0

    :catchall_0
    move-exception p0

    if-eqz v0, :cond_1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    throw p0

    :catch_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string v1, "Future was expected to be done: %s"

    invoke-static {v1, p0}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final O()Li0/f;
    .locals 20

    const/high16 v0, 0x40800000    # 4.0f

    const/high16 v1, 0x3f800000    # 1.0f

    const v2, -0x4119999a    # -0.45f

    const/high16 v3, 0x40c00000    # 6.0f

    const/high16 v4, 0x41980000    # 19.0f

    const/high16 v5, 0x41600000    # 14.0f

    const/high16 v6, -0x40800000    # -1.0f

    const/high16 v7, 0x40a00000    # 5.0f

    sget-object v8, Landroid/support/v4/media/session/b;->e:Li0/f;

    if-eqz v8, :cond_0

    return-object v8

    :cond_0
    new-instance v8, Li0/e;

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-string v10, "Rounded.OpenInNew"

    const/high16 v11, 0x41c00000    # 24.0f

    const/high16 v12, 0x41c00000    # 24.0f

    const/high16 v13, 0x41c00000    # 24.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const-wide/16 v15, 0x0

    const/16 v19, 0x60

    move-object v9, v8

    invoke-direct/range {v9 .. v19}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v9, Li0/G;->a:I

    new-instance v9, Lc0/S;

    sget-wide v10, Lc0/u;->b:J

    invoke-direct {v9, v10, v11}, Lc0/S;-><init>(J)V

    new-instance v10, LE2/z;

    const/4 v11, 0x3

    const/4 v12, 0x0

    invoke-direct {v10, v11, v12}, LE2/z;-><init>(IZ)V

    const/high16 v11, 0x41900000    # 18.0f

    invoke-virtual {v10, v11, v4}, LE2/z;->m(FF)V

    invoke-virtual {v10, v3}, LE2/z;->i(F)V

    const/high16 v15, -0x40800000    # -1.0f

    const v16, -0x4119999a    # -0.45f

    const/high16 v17, -0x40800000    # -1.0f

    const/high16 v18, -0x40800000    # -1.0f

    const v13, -0x40f33333    # -0.55f

    const/4 v14, 0x0

    move-object v12, v10

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10, v3}, LE2/z;->q(F)V

    const v15, 0x3ee66666    # 0.45f

    const/high16 v16, -0x40800000    # -1.0f

    const/high16 v17, 0x3f800000    # 1.0f

    const/4 v13, 0x0

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10, v7}, LE2/z;->j(F)V

    const/high16 v15, 0x3f800000    # 1.0f

    const v16, -0x4119999a    # -0.45f

    const v13, 0x3f0ccccd    # 0.55f

    const/4 v14, 0x0

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10, v2, v6, v6, v6}, LE2/z;->o(FFFF)V

    invoke-virtual {v10, v7}, LE2/z;->i(F)V

    const/high16 v15, -0x40000000    # -2.0f

    const v16, 0x3f666666    # 0.9f

    const/high16 v17, -0x40000000    # -2.0f

    const/high16 v18, 0x40000000    # 2.0f

    const v13, -0x4071eb85    # -1.11f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10, v5}, LE2/z;->r(F)V

    const v15, 0x3f666666    # 0.9f

    const/high16 v16, 0x40000000    # 2.0f

    const/high16 v17, 0x40000000    # 2.0f

    const/4 v13, 0x0

    const v14, 0x3f8ccccd    # 1.1f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10, v5}, LE2/z;->j(F)V

    const/high16 v15, 0x40000000    # 2.0f

    const v16, -0x4099999a    # -0.9f

    const/high16 v18, -0x40000000    # -2.0f

    const v13, 0x3f8ccccd    # 1.1f

    const/4 v14, 0x0

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const/high16 v3, -0x3f400000    # -6.0f

    invoke-virtual {v10, v3}, LE2/z;->r(F)V

    const v15, -0x4119999a    # -0.45f

    const/high16 v16, -0x40800000    # -1.0f

    const/high16 v17, -0x40800000    # -1.0f

    const/high16 v18, -0x40800000    # -1.0f

    const/4 v13, 0x0

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v3, 0x3ee66666    # 0.45f

    invoke-virtual {v10, v6, v3, v6, v1}, LE2/z;->o(FFFF)V

    invoke-virtual {v10, v7}, LE2/z;->r(F)V

    const/high16 v16, 0x3f800000    # 1.0f

    const/high16 v18, 0x3f800000    # 1.0f

    const v14, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10}, LE2/z;->f()V

    invoke-virtual {v10, v5, v0}, LE2/z;->m(FF)V

    const v15, 0x3ee66666    # 0.45f

    const/high16 v17, 0x3f800000    # 1.0f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v3, 0x4025c28f    # 2.59f

    invoke-virtual {v10, v3}, LE2/z;->j(F)V

    const v3, -0x3eedeb85    # -9.13f

    const v5, 0x4112147b    # 9.13f

    invoke-virtual {v10, v3, v5}, LE2/z;->l(FF)V

    const v15, -0x413851ec    # -0.39f

    const v16, 0x3f828f5c    # 1.02f

    const/16 v17, 0x0

    const v18, 0x3fb47ae1    # 1.41f

    const v13, -0x413851ec    # -0.39f

    const v14, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v15, 0x3f828f5c    # 1.02f

    const v16, 0x3ec7ae14    # 0.39f

    const v17, 0x3fb47ae1    # 1.41f

    const/16 v18, 0x0

    const v13, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v3, 0x40cd1eb8    # 6.41f

    invoke-virtual {v10, v4, v3}, LE2/z;->k(FF)V

    const/high16 v3, 0x41100000    # 9.0f

    invoke-virtual {v10, v3}, LE2/z;->q(F)V

    const v15, 0x3ee66666    # 0.45f

    const/high16 v16, 0x3f800000    # 1.0f

    const/high16 v17, 0x3f800000    # 1.0f

    const/high16 v18, 0x3f800000    # 1.0f

    const/4 v13, 0x0

    const v14, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10, v1, v2, v1, v6}, LE2/z;->o(FFFF)V

    invoke-virtual {v10, v0}, LE2/z;->q(F)V

    const v15, -0x4119999a    # -0.45f

    const/high16 v16, -0x40800000    # -1.0f

    const/high16 v17, -0x40800000    # -1.0f

    const/high16 v18, -0x40800000    # -1.0f

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const/high16 v0, -0x3f600000    # -5.0f

    invoke-virtual {v10, v0}, LE2/z;->j(F)V

    const/high16 v15, -0x40800000    # -1.0f

    const v16, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const v13, -0x40f33333    # -0.55f

    const/4 v14, 0x0

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10}, LE2/z;->f()V

    iget-object v0, v10, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v8, v0, v9}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v8}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Landroid/support/v4/media/session/b;->e:Li0/f;

    return-object v0
.end method

.method public static final P()Li0/f;
    .locals 22

    const/high16 v0, 0x41600000    # 14.0f

    const/high16 v1, 0x41500000    # 13.0f

    const/high16 v2, 0x40c00000    # 6.0f

    const/high16 v3, -0x3fc00000    # -3.0f

    const/high16 v4, 0x41200000    # 10.0f

    const v5, -0x4119999a    # -0.45f

    const v6, 0x3ee66666    # 0.45f

    const/high16 v7, -0x40800000    # -1.0f

    const/high16 v8, 0x3f800000    # 1.0f

    const/high16 v9, 0x40400000    # 3.0f

    sget-object v10, Landroid/support/v4/media/session/b;->f:Li0/f;

    if-eqz v10, :cond_0

    return-object v10

    :cond_0
    new-instance v10, Li0/e;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-string v12, "Rounded.PlaylistAdd"

    const/high16 v13, 0x41c00000    # 24.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const/high16 v16, 0x41c00000    # 24.0f

    const-wide/16 v17, 0x0

    const/16 v21, 0x60

    move-object v11, v10

    invoke-direct/range {v11 .. v21}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v11, Li0/G;->a:I

    new-instance v11, Lc0/S;

    sget-wide v12, Lc0/u;->b:J

    invoke-direct {v11, v12, v13}, Lc0/S;-><init>(J)V

    new-instance v12, LE2/z;

    const/4 v13, 0x3

    const/4 v14, 0x0

    invoke-direct {v12, v13, v14}, LE2/z;-><init>(IZ)V

    invoke-virtual {v12, v1, v4}, LE2/z;->m(FF)V

    invoke-virtual {v12, v9, v4}, LE2/z;->k(FF)V

    const/high16 v17, -0x40800000    # -1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v19, -0x40800000    # -1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    const v15, -0x40f33333    # -0.55f

    const/16 v16, 0x0

    move-object v14, v12

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v6, v8, v8, v8}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v4}, LE2/z;->j(F)V

    const/high16 v17, 0x3f800000    # 1.0f

    const v18, -0x4119999a    # -0.45f

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, -0x40800000    # -1.0f

    const v15, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v5, v7, v7, v7}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    invoke-virtual {v12, v1, v2}, LE2/z;->m(FF)V

    invoke-virtual {v12, v9, v2}, LE2/z;->k(FF)V

    const/high16 v17, -0x40800000    # -1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v19, -0x40800000    # -1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    const v15, -0x40f33333    # -0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v6, v8, v8, v8}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v4}, LE2/z;->j(F)V

    const/high16 v17, 0x3f800000    # 1.0f

    const v18, -0x4119999a    # -0.45f

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, -0x40800000    # -1.0f

    const v15, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v5, v7, v7, v7}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v1, 0x41900000    # 18.0f

    invoke-virtual {v12, v1, v0}, LE2/z;->m(FF)V

    invoke-virtual {v12, v3}, LE2/z;->r(F)V

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const/4 v15, 0x0

    const v16, -0x40f33333    # -0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v7, v6, v7, v8}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v9}, LE2/z;->r(F)V

    invoke-virtual {v12, v3}, LE2/z;->j(F)V

    const/high16 v17, -0x40800000    # -1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v20, 0x3f800000    # 1.0f

    const v15, -0x40f33333    # -0.55f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v6, v8, v8, v8}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v9}, LE2/z;->j(F)V

    invoke-virtual {v12, v9}, LE2/z;->r(F)V

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    const v16, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v8, v5, v8, v7}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v3}, LE2/z;->r(F)V

    invoke-virtual {v12, v9}, LE2/z;->j(F)V

    const/high16 v17, 0x3f800000    # 1.0f

    const v18, -0x4119999a    # -0.45f

    const/high16 v20, -0x40800000    # -1.0f

    const v15, 0x3f0ccccd    # 0.55f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v5, v7, v7, v7}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v3}, LE2/z;->j(F)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v1, 0x41800000    # 16.0f

    invoke-virtual {v12, v9, v1}, LE2/z;->m(FF)V

    invoke-virtual {v12, v2}, LE2/z;->j(F)V

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v5, v7, v7, v7}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v9, v0}, LE2/z;->k(FF)V

    const/high16 v17, -0x40800000    # -1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v19, -0x40800000    # -1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    const v15, -0x40f33333    # -0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v6, v8, v8, v8}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    iget-object v0, v12, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v10, v0, v11}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v10}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Landroid/support/v4/media/session/b;->f:Li0/f;

    return-object v0
.end method

.method public static final Q()Li0/f;
    .locals 12

    sget-object v0, Landroid/support/v4/media/session/b;->g:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Search"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, LE2/z;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LE2/z;-><init>(IZ)V

    const/high16 v3, 0x41780000    # 15.5f

    const/high16 v11, 0x41600000    # 14.0f

    invoke-virtual {v2, v3, v11}, LE2/z;->m(FF)V

    const v4, -0x40b5c28f    # -0.79f

    invoke-virtual {v2, v4}, LE2/z;->j(F)V

    const v4, -0x4170a3d7    # -0.28f

    const v5, -0x4175c28f    # -0.27f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v7, 0x3fe8f5c3    # 1.82f

    const v8, -0x3fac28f6    # -3.31f

    const v5, 0x3f99999a    # 1.2f

    const v6, -0x404ccccd    # -1.4f

    const v9, 0x3fbd70a4    # 1.48f

    const v10, -0x3f551eb8    # -5.34f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x3fcd70a4    # -2.79f

    const/high16 v8, -0x3f600000    # -5.0f

    const v5, -0x410f5c29    # -0.47f

    const v6, -0x3fce147b    # -2.78f

    const v9, -0x3f4d1eb8    # -5.59f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x3f06b852    # -7.79f

    const v8, 0x40428f5c    # 3.04f

    const v5, -0x3f78a3d7    # -4.23f

    const v6, -0x40fae148    # -0.52f

    const v9, -0x3f175c29    # -7.27f

    const v10, 0x40e8a3d7    # 7.27f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x4023d70a    # 2.56f

    const v8, 0x40a3d70a    # 5.12f

    const v5, 0x3eae147b    # 0.34f

    const v6, 0x40333333    # 2.8f

    const v9, 0x40aae148    # 5.34f

    const v10, 0x40b2e148    # 5.59f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x407c28f6    # 3.94f

    const v8, -0x4170a3d7    # -0.28f

    const v5, 0x4001eb85    # 2.03f

    const v6, 0x3eae147b    # 0.34f

    const v10, -0x40428f5c    # -1.48f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x3e8a3d71    # 0.27f

    const v5, 0x3e8f5c29    # 0.28f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v4, 0x3f4a3d71    # 0.79f

    invoke-virtual {v2, v4}, LE2/z;->r(F)V

    const/high16 v4, 0x40880000    # 4.25f

    invoke-virtual {v2, v4, v4}, LE2/z;->l(FF)V

    const v7, 0x3f8a3d71    # 1.08f

    const v8, 0x3ed1eb85    # 0.41f

    const v5, 0x3ed1eb85    # 0.41f

    const v6, 0x3ed1eb85    # 0.41f

    const v9, 0x3fbeb852    # 1.49f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3ed1eb85    # 0.41f

    const v8, -0x4075c28f    # -1.08f

    const v6, -0x412e147b    # -0.41f

    const/4 v9, 0x0

    const v10, -0x404147ae    # -1.49f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v3, 0x41180000    # 9.5f

    invoke-virtual {v2, v3, v11}, LE2/z;->m(FF)V

    const/high16 v7, 0x40a00000    # 5.0f

    const v8, 0x413fd70a    # 11.99f

    const v5, 0x40e051ec    # 7.01f

    const/high16 v6, 0x41600000    # 14.0f

    const/high16 v9, 0x40a00000    # 5.0f

    const/high16 v10, 0x41180000    # 9.5f

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    const/high16 v4, 0x40a00000    # 5.0f

    invoke-virtual {v2, v5, v4, v3, v4}, LE2/z;->n(FFFF)V

    invoke-virtual {v2, v11, v5, v11, v3}, LE2/z;->n(FFFF)V

    const v4, 0x413fd70a    # 11.99f

    invoke-virtual {v2, v4, v11, v3, v11}, LE2/z;->n(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Landroid/support/v4/media/session/b;->g:Li0/f;

    return-object v0
.end method

.method public static final R()Li0/f;
    .locals 12

    sget-object v0, Landroid/support/v4/media/session/b;->h:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.TrendingUp"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, LE2/z;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LE2/z;-><init>(IZ)V

    const v3, 0x4186cccd    # 16.85f

    const v4, 0x40db3333    # 6.85f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const v3, 0x3fb851ec    # 1.44f

    invoke-virtual {v2, v3, v3}, LE2/z;->l(FF)V

    const v4, -0x3f63d70a    # -4.88f

    const v5, 0x409c28f6    # 4.88f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v4, -0x3fad70a4    # -3.29f

    invoke-virtual {v2, v4, v4}, LE2/z;->l(FF)V

    const v7, -0x407d70a4    # -1.02f

    const v8, -0x413851ec    # -0.39f

    const v5, -0x413851ec    # -0.39f

    const v6, -0x413851ec    # -0.39f

    const v9, -0x404b851f    # -1.41f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v4, -0x3f400000    # -6.0f

    const v5, 0x40c051ec    # 6.01f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v7, -0x413851ec    # -0.39f

    const v8, 0x3f828f5c    # 1.02f

    const v5, -0x413851ec    # -0.39f

    const v6, 0x3ec7ae14    # 0.39f

    const/4 v9, 0x0

    const v10, 0x3fb47ae1    # 1.41f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x41168f5c    # 9.41f

    const/high16 v5, 0x41400000    # 12.0f

    invoke-virtual {v2, v4, v5}, LE2/z;->k(FF)V

    const v4, 0x40528f5c    # 3.29f

    invoke-virtual {v2, v4, v4}, LE2/z;->l(FF)V

    const v5, 0x3ec7ae14    # 0.39f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x40b2e148    # 5.59f

    const v5, -0x3f4d70a4    # -5.58f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    invoke-virtual {v2, v3, v3}, LE2/z;->l(FF)V

    const v7, 0x3f59999a    # 0.85f

    const v8, 0x3db851ec    # 0.09f

    const v5, 0x3e9eb852    # 0.31f

    const v6, 0x3e9eb852    # 0.31f

    const v9, 0x3f59999a    # 0.85f

    const v10, -0x414ccccd    # -0.35f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x40d00000    # 6.5f

    invoke-virtual {v2, v3}, LE2/z;->q(F)V

    const v7, -0x41a8f5c3    # -0.21f

    const/high16 v8, -0x41000000    # -0.5f

    const v5, 0x3c23d70a    # 0.01f

    const v6, -0x4170a3d7    # -0.28f

    const v9, -0x41051eb8    # -0.49f

    const/high16 v10, -0x41000000    # -0.5f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, -0x3f76b852    # -4.29f

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const v7, -0x40d47ae1    # -0.67f

    const v8, 0x3f0a3d71    # 0.54f

    const v5, -0x4119999a    # -0.45f

    const/4 v6, 0x0

    const v9, -0x4147ae14    # -0.36f

    const v10, 0x3f59999a    # 0.85f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Landroid/support/v4/media/session/b;->h:Li0/f;

    return-object v0
.end method

.method public static S(Ljava/lang/Object;)Lcom/google/common/util/concurrent/w;
    .locals 1

    if-nez p0, :cond_0

    sget-object p0, Lcom/google/common/util/concurrent/w;->e:Lcom/google/common/util/concurrent/w;

    return-object p0

    :cond_0
    new-instance v0, Lcom/google/common/util/concurrent/w;

    invoke-direct {v0, p0}, Lcom/google/common/util/concurrent/w;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static T(I)Z
    .locals 1

    invoke-static {p0}, Ljava/lang/Character;->getType(I)I

    move-result p0

    const/16 v0, 0x17

    if-eq p0, v0, :cond_1

    const/16 v0, 0x14

    if-eq p0, v0, :cond_1

    const/16 v0, 0x16

    if-eq p0, v0, :cond_1

    const/16 v0, 0x1e

    if-eq p0, v0, :cond_1

    const/16 v0, 0x1d

    if-eq p0, v0, :cond_1

    const/16 v0, 0x18

    if-eq p0, v0, :cond_1

    const/16 v0, 0x15

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static U(LD2/e;)LM2/k;
    .locals 1

    new-instance v0, LM2/k;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p0, v0, v0}, Ld1/S;->h(LD2/e;Lu2/d;Lu2/d;)Lu2/d;

    move-result-object p0

    iput-object p0, v0, LM2/k;->f:Lu2/d;

    return-object v0
.end method

.method public static final V(LV1/T2;)Li0/f;
    .locals 12

    const/4 v0, 0x3

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_3

    const/4 v1, 0x1

    if-eq p0, v1, :cond_2

    const/4 v1, 0x2

    if-eq p0, v1, :cond_1

    if-ne p0, v0, :cond_0

    invoke-static {}, LE1/b;->P()Li0/f;

    move-result-object p0

    goto/16 :goto_0

    :cond_0
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_1
    invoke-static {}, LG2/a;->z()Li0/f;

    move-result-object p0

    goto/16 :goto_0

    :cond_2
    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object p0

    goto/16 :goto_0

    :cond_3
    sget-object p0, Landroid/support/v4/media/session/b;->c:Li0/f;

    if-eqz p0, :cond_4

    goto/16 :goto_0

    :cond_4
    new-instance p0, Li0/e;

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    const-string v2, "Rounded.Home"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v1, p0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, LE2/z;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, LE2/z;-><init>(IZ)V

    const/high16 v0, 0x41200000    # 10.0f

    const/high16 v3, 0x41980000    # 19.0f

    invoke-virtual {v2, v0, v3}, LE2/z;->m(FF)V

    const/high16 v0, -0x3f600000    # -5.0f

    invoke-virtual {v2, v0}, LE2/z;->r(F)V

    const/high16 v0, 0x40800000    # 4.0f

    invoke-virtual {v2, v0}, LE2/z;->j(F)V

    const/high16 v0, 0x40a00000    # 5.0f

    invoke-virtual {v2, v0}, LE2/z;->r(F)V

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const v6, 0x3f0ccccd    # 0.55f

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x40400000    # 3.0f

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const/high16 v10, -0x40800000    # -1.0f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, -0x4119999a    # -0.45f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v4, -0x3f200000    # -7.0f

    invoke-virtual {v2, v4}, LE2/z;->r(F)V

    const v4, 0x3fd9999a    # 1.7f

    invoke-virtual {v2, v4}, LE2/z;->j(F)V

    const v9, 0x3ea8f5c3    # 0.33f

    const v10, -0x40a147ae    # -0.87f

    const v5, 0x3eeb851f    # 0.46f

    const v7, 0x3f2e147b    # 0.68f

    const v8, -0x40ee147b    # -0.57f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x414ab852    # 12.67f

    const v5, 0x40666666    # 3.6f

    invoke-virtual {v2, v4, v5}, LE2/z;->k(FF)V

    const v9, -0x40547ae1    # -1.34f

    const/4 v10, 0x0

    const v5, -0x413d70a4    # -0.38f

    const v6, -0x4151eb85    # -0.34f

    const v7, -0x408a3d71    # -0.96f

    const v8, -0x4151eb85    # -0.34f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, -0x3efa3d71    # -8.36f

    const v5, 0x40f0f5c3    # 7.53f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v9, 0x3ea8f5c3    # 0.33f

    const v10, 0x3f5eb852    # 0.87f

    const v5, -0x4151eb85    # -0.34f

    const v6, 0x3e99999a    # 0.3f

    const v7, -0x41fae148    # -0.13f

    const v8, 0x3f5eb852    # 0.87f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v0}, LE2/z;->i(F)V

    const/high16 v0, 0x40e00000    # 7.0f

    invoke-virtual {v2, v0}, LE2/z;->r(F)V

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const v6, 0x3f0ccccd    # 0.55f

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const/high16 v10, -0x40800000    # -1.0f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, -0x4119999a    # -0.45f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v0, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {p0, v0, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {p0}, Li0/e;->b()Li0/f;

    move-result-object p0

    sput-object p0, Landroid/support/v4/media/session/b;->c:Li0/f;

    :goto_0
    return-object p0
.end method

.method public static final W(Ljava/lang/String;)J
    .locals 5

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-lez v0, :cond_0

    const-string v3, "+-"

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v3, v4}, LN2/o;->w0(Ljava/lang/CharSequence;C)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v1

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    sub-int/2addr v0, v3

    const/16 v4, 0x10

    if-le v0, v4, :cond_4

    new-instance v0, LK2/d;

    invoke-static {p0}, LN2/o;->A0(Ljava/lang/CharSequence;)I

    move-result v4

    invoke-direct {v0, v3, v4, v1}, LK2/b;-><init>(III)V

    instance-of v3, v0, Ljava/util/Collection;

    if-eqz v3, :cond_1

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, LK2/b;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    move-object v3, v0

    check-cast v3, LK2/c;

    iget-boolean v3, v3, LK2/c;->f:Z

    if-eqz v3, :cond_2

    move-object v3, v0

    check-cast v3, LK2/c;

    invoke-virtual {v3}, LK2/c;->a()I

    move-result v3

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x30

    if-gt v4, v3, :cond_4

    const/16 v4, 0x3a

    if-ge v3, v4, :cond_4

    goto :goto_1

    :cond_2
    :goto_2
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result p0

    const/16 v0, 0x2d

    if-ne p0, v0, :cond_3

    const-wide/high16 v0, -0x8000000000000000L

    goto :goto_3

    :cond_3
    const-wide v0, 0x7fffffffffffffffL

    :goto_3
    return-wide v0

    :cond_4
    const-string v0, "+"

    invoke-static {p0, v2, v0}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {v1, p0}, LN2/o;->x0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :cond_5
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method

.method public static final X(J)J
    .locals 4

    invoke-static {p0, p1}, Lb0/c;->d(J)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {p0, p1}, Lb0/c;->e(J)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    int-to-long v0, v0

    const/16 p1, 0x20

    shl-long/2addr v0, p1

    int-to-long p0, p0

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final Y(ILjava/lang/Object;LI0/a;LI0/y;I)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Landroid/graphics/Typeface;

    if-nez v0, :cond_0

    return-object p1

    :cond_0
    const/4 v0, 0x1

    invoke-static {p0, v0}, LI0/t;->a(II)Z

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-nez v1, :cond_1

    invoke-static {p0, v2}, LI0/t;->a(II)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_1
    iget-object v1, p2, LI0/a;->b:LI0/y;

    invoke-static {v1, p3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    sget-object v1, LI0/y;->g:LI0/y;

    invoke-virtual {p3, v1}, LI0/y;->a(LI0/y;)I

    move-result v4

    if-ltz v4, :cond_2

    iget-object v4, p2, LI0/a;->b:LI0/y;

    iget v4, v4, LI0/y;->d:I

    iget v1, v1, LI0/y;->d:I

    invoke-static {v4, v1}, LE2/l;->f(II)I

    move-result v1

    if-gez v1, :cond_2

    move v1, v0

    goto :goto_0

    :cond_2
    move v1, v3

    :goto_0
    invoke-static {p0, v0}, LI0/t;->a(II)Z

    move-result v4

    const/4 v5, 0x3

    if-nez v4, :cond_3

    invoke-static {p0, v5}, LI0/t;->a(II)Z

    move-result p0

    if-eqz p0, :cond_4

    :cond_3
    iget p0, p2, LI0/a;->c:I

    invoke-static {p4, p0}, LI0/s;->a(II)Z

    move-result p0

    if-nez p0, :cond_4

    move p0, v0

    goto :goto_1

    :cond_4
    move p0, v3

    :goto_1
    if-nez p0, :cond_5

    if-nez v1, :cond_5

    return-object p1

    :cond_5
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1c

    if-ge v4, v6, :cond_a

    if-eqz p0, :cond_6

    invoke-static {p4, v0}, LI0/s;->a(II)Z

    move-result p0

    if-eqz p0, :cond_6

    move p0, v0

    goto :goto_2

    :cond_6
    move p0, v3

    :goto_2
    if-eqz p0, :cond_7

    if-eqz v1, :cond_7

    move v0, v5

    goto :goto_3

    :cond_7
    if-eqz v1, :cond_8

    goto :goto_3

    :cond_8
    if-eqz p0, :cond_9

    move v0, v2

    goto :goto_3

    :cond_9
    move v0, v3

    :goto_3
    check-cast p1, Landroid/graphics/Typeface;

    invoke-static {p1, v0}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p0

    goto :goto_6

    :cond_a
    if-eqz v1, :cond_b

    iget p3, p3, LI0/y;->d:I

    goto :goto_4

    :cond_b
    iget-object p3, p2, LI0/a;->b:LI0/y;

    iget p3, p3, LI0/y;->d:I

    :goto_4
    if-eqz p0, :cond_c

    invoke-static {p4, v0}, LI0/s;->a(II)Z

    move-result p0

    goto :goto_5

    :cond_c
    iget p0, p2, LI0/a;->c:I

    invoke-static {p0, v0}, LI0/s;->a(II)Z

    move-result p0

    :goto_5
    sget-object p2, LI0/I;->a:LI0/I;

    check-cast p1, Landroid/graphics/Typeface;

    invoke-virtual {p2, p1, p3, p0}, LI0/I;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p0

    :goto_6
    return-object p0
.end method

.method public static final Z(JLO2/c;)J
    .locals 7

    const-string v0, "unit"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, LO2/c;->e:LO2/c;

    const-string v1, "sourceUnit"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p2, p2, LO2/c;->d:Ljava/util/concurrent/TimeUnit;

    const-wide v1, 0x3ffffffffffa14bfL    # 1.9999999999138678

    iget-object v0, v0, LO2/c;->d:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p2, v1, v2, v0}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v1

    neg-long v3, v1

    cmp-long v3, v3, p0

    if-gtz v3, :cond_0

    cmp-long v1, p0, v1

    if-gtz v1, :cond_0

    invoke-virtual {v0, p0, p1, p2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide p0

    const/4 p2, 0x1

    shl-long/2addr p0, p2

    sget p2, LO2/a;->g:I

    sget p2, LO2/b;->a:I

    return-wide p0

    :cond_0
    sget-object v0, LO2/c;->f:LO2/c;

    const-string v1, "targetUnit"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v0, LO2/c;->d:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, p0, p1, p2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v1

    const-wide v3, -0x3fffffffffffffffL    # -2.0000000000000004

    const-wide v5, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-static/range {v1 .. v6}, LE1/b;->D(JJJ)J

    move-result-wide p0

    invoke-static {p0, p1}, Landroid/support/v4/media/session/b;->G(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final a(LV1/S2;LJ/p;I)V
    .locals 11

    const-string v0, "vm"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x26352e42

    invoke-virtual {p1, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p2, 0x6

    const/4 v1, 0x4

    const/4 v2, 0x2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    or-int/2addr v0, p2

    goto :goto_1

    :cond_1
    move v0, p2

    :goto_1
    and-int/lit8 v0, v0, 0x3

    if-ne v0, v2, :cond_3

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LJ/p;->Q()V

    goto/16 :goto_4

    :cond_3
    :goto_2
    sget-object v0, Lq1/e;->a:LJ/p0;

    invoke-virtual {p1, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/lifecycle/t;

    sget-object v4, Landroidx/lifecycle/o;->g:Landroidx/lifecycle/o;

    sget-object v5, Lu2/j;->d:Lu2/j;

    iget-object v6, p0, LV1/S2;->n:LT2/A;

    invoke-virtual {v6}, LT2/A;->getValue()Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v0}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object v3

    filled-new-array {v6, v3, v4, v5}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p1, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v2, v7

    invoke-virtual {p1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v2, v7

    invoke-virtual {p1, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v2, v7

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v9, LJ/l;->a:LJ/W;

    if-nez v2, :cond_4

    if-ne v7, v9, :cond_5

    :cond_4
    new-instance v10, Lq1/c;

    const/4 v7, 0x0

    move-object v2, v10

    invoke-direct/range {v2 .. v7}, Lq1/c;-><init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;Lu2/i;LT2/A;Lu2/d;)V

    invoke-virtual {p1, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v7, v10

    :cond_5
    check-cast v7, LD2/e;

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_6

    sget-object v2, LJ/W;->i:LJ/W;

    invoke-static {v8, v2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {p1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    check-cast v2, LJ/c0;

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_7

    if-ne v3, v9, :cond_8

    :cond_7
    new-instance v3, LJ/Q0;

    const/4 v1, 0x0

    invoke-direct {v3, v7, v2, v1}, LJ/Q0;-><init>(LD2/e;LJ/c0;Lu2/d;)V

    invoke-virtual {p1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, LD2/e;

    iget-object v1, p1, LJ/p;->b:LJ/r;

    invoke-virtual {v1}, LJ/r;->h()Lu2/i;

    move-result-object v1

    array-length v4, v0

    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    array-length v4, v0

    const/4 v5, 0x0

    move v6, v5

    move v7, v6

    :goto_3
    if-ge v6, v4, :cond_9

    aget-object v8, v0, v6

    invoke-virtual {p1, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_9
    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v7, :cond_a

    if-ne v0, v9, :cond_b

    :cond_a
    new-instance v0, LJ/T;

    invoke-direct {v0, v1, v3}, LJ/T;-><init>(Lu2/i;LD2/e;)V

    invoke-virtual {p1, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    sget-object v0, LU1/m;->a:LJ/Y0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-object v1, v1, LV1/j4;->V:LU1/n;

    invoke-virtual {v0, v1}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v0

    sget-object v1, LV1/C0;->a:LJ/Y0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v3

    if-nez v3, :cond_c

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->V:LU1/n;

    iget-object v3, v3, LU1/n;->b:LU1/o;

    sget-object v4, LU1/o;->g:LU1/o;

    if-ne v3, v4, :cond_d

    :cond_c
    const/4 v5, 0x1

    :cond_d
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v1, v3}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v1

    filled-new-array {v0, v1}, [LJ/q0;

    move-result-object v0

    new-instance v1, LV1/H;

    invoke-direct {v1, v2, p0}, LV1/H;-><init>(LJ/c0;LV1/S2;)V

    const v2, 0x32ae5182

    invoke-static {v2, v1, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, p1, v2}, LJ/d;->b([LJ/q0;LR/a;LJ/p;I)V

    :goto_4
    invoke-virtual {p1}, LJ/p;->u()LJ/s0;

    move-result-object p1

    if-eqz p1, :cond_e

    new-instance v0, LV1/w;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p2, v1}, LV1/w;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static a0(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    invoke-static {p0, v0}, Landroid/support/v4/media/session/b;->J(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p0, "Hyphens.None"

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    invoke-static {p0, v0}, Landroid/support/v4/media/session/b;->J(II)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p0, "Hyphens.Auto"

    goto :goto_0

    :cond_1
    const/high16 v0, -0x80000000

    invoke-static {p0, v0}, Landroid/support/v4/media/session/b;->J(II)Z

    move-result p0

    if-eqz p0, :cond_2

    const-string p0, "Hyphens.Unspecified"

    goto :goto_0

    :cond_2
    const-string p0, "Invalid"

    :goto_0
    return-object p0
.end method

.method public static final b(LV1/j4;LV1/S2;LV/q;LJ/p;I)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v0, p3

    move/from16 v13, p4

    const v2, -0x5b68e5f8

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v13, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v13

    goto :goto_1

    :cond_1
    move v2, v13

    :goto_1
    and-int/lit8 v4, v13, 0x30

    const/16 v5, 0x10

    move-object/from16 v14, p1

    if-nez v4, :cond_3

    invoke-virtual {v0, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    move v4, v5

    :goto_2
    or-int/2addr v2, v4

    :cond_3
    and-int/lit16 v4, v13, 0x180

    if-nez v4, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v2, v4

    :cond_5
    and-int/lit16 v2, v2, 0x93

    const/16 v4, 0x92

    if-ne v2, v4, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto :goto_7

    :cond_7
    :goto_4
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, LW1/a;

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, LW1/b;

    iget-object v2, v1, LV1/j4;->n:LV1/F0;

    if-nez v2, :cond_8

    iget-object v2, v1, LV1/j4;->l:LV1/T2;

    :goto_5
    move-object v7, v2

    goto :goto_6

    :cond_8
    const/4 v2, 0x0

    goto :goto_5

    :goto_6
    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/16 v2, 0x3e7

    int-to-float v2, v2

    const/4 v6, 0x5

    int-to-float v6, v6

    new-instance v12, Lt/Z;

    invoke-direct {v12, v6, v6, v6, v6}, Lt/Z;-><init>(FFFF)V

    int-to-float v15, v5

    new-instance v5, LV1/p;

    const/4 v11, 0x1

    move-object v6, v5

    move-object/from16 v9, p1

    invoke-direct/range {v6 .. v11}, LV1/p;-><init>(Ljava/lang/Object;LW1/a;Ljava/lang/Object;LW1/b;I)V

    const v6, 0x56109499

    invoke-static {v6, v5, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v9

    const/16 v16, 0x10

    const/4 v8, 0x0

    const v11, 0x30db0

    move v5, v2

    move-object v6, v12

    move v7, v15

    move-object/from16 v10, p3

    move/from16 v12, v16

    invoke-static/range {v4 .. v12}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_7
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_9

    new-instance v7, LV1/y;

    const/4 v5, 0x0

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/y;-><init>(LV1/j4;LV1/S2;LV/q;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_9
    return-void
.end method

.method public static b0(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 2

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    const-class v1, Landroid/support/v4/media/session/b;

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    :try_start_0
    invoke-virtual {p0}, Landroid/os/BaseBundle;->isEmpty()Z
    :try_end_0
    .catch Landroid/os/BadParcelableException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const-string p0, "MediaSessionCompat"

    const-string v1, "Could not unparcel the data."

    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-object v0
.end method

.method public static final c(ZLD2/a;LJ/p;I)V
    .locals 35

    move/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    const v1, -0x276cdfb8

    invoke-virtual {v15, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v14, 0x6

    const/16 v17, 0x2

    const/4 v8, 0x4

    if-nez v1, :cond_1

    invoke-virtual {v15, v0}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_0

    move v1, v8

    goto :goto_0

    :cond_0
    move/from16 v1, v17

    :goto_0
    or-int/2addr v1, v14

    goto :goto_1

    :cond_1
    move v1, v14

    :goto_1
    and-int/lit8 v2, v14, 0x30

    const/16 v3, 0x10

    const/16 v9, 0x20

    if-nez v2, :cond_3

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v9

    goto :goto_2

    :cond_2
    move v2, v3

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit8 v1, v1, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v3, v15

    goto/16 :goto_12

    :cond_5
    :goto_3
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v13, v1

    check-cast v13, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v12, v1

    check-cast v12, LW1/b;

    sget-object v11, LV/n;->a:LV/n;

    int-to-float v1, v3

    invoke-static {v1}, Lx/e;->a(F)Lx/d;

    move-result-object v1

    invoke-static {v11, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v2, 0x0

    const/4 v6, 0x7

    move-object/from16 v5, p1

    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v1

    int-to-float v2, v8

    invoke-static {v1, v2, v2}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->n:LV/h;

    sget-object v3, Lt/i;->a:Lt/g0;

    const/16 v4, 0x30

    invoke-static {v3, v2, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_6

    invoke-virtual {v15, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v15, LJ/p;->O:Z

    if-nez v8, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_8

    :cond_7
    invoke-static {v3, v15, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {p2 .. p2}, Lf/b;->l(LJ/p;)Lh0/b;

    move-result-object v8

    sget-object v1, Ls0/i;->a:Ls0/L;

    if-eqz v0, :cond_9

    :goto_5
    int-to-float v9, v9

    goto :goto_6

    :cond_9
    const/16 v9, 0x2a

    goto :goto_5

    :goto_6
    invoke-static {v11, v9}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v9

    if-eqz v0, :cond_a

    const/16 v10, 0xa

    :goto_7
    int-to-float v10, v10

    goto :goto_8

    :cond_a
    const/16 v10, 0xd

    goto :goto_7

    :goto_8
    invoke-static {v10}, Lx/e;->a(F)Lx/d;

    move-result-object v10

    invoke-static {v9, v10}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v10

    const/16 v16, 0x0

    const/16 v18, 0x0

    const-string v9, "AR MUSIC"

    const/16 v19, 0x0

    const/16 v20, 0x6030

    move-object/from16 v33, v11

    move-object/from16 v11, v19

    move-object/from16 v34, v12

    move-object v12, v1

    move-object v1, v13

    move/from16 v13, v16

    move-object/from16 v14, v18

    move-object/from16 v15, p2

    move/from16 v16, v20

    invoke-static/range {v8 .. v16}, Lf/b;->a(Lh0/b;Ljava/lang/String;LV/q;LV/d;Ls0/j;FLc0/l;LJ/p;I)V

    const/16 v10, 0x8

    if-eqz v0, :cond_b

    int-to-float v8, v10

    :goto_9
    move-object/from16 v9, v33

    goto :goto_a

    :cond_b
    const/16 v8, 0xb

    int-to-float v8, v8

    goto :goto_9

    :goto_a
    invoke-static {v9, v8}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v8

    move-object/from16 v11, p2

    invoke-static {v11, v8}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v8, Lt/i;->c:Lt/c;

    sget-object v12, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v8, v12, v11, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v12, v11, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v11, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v14, v11, LJ/p;->O:Z

    if-eqz v14, :cond_c

    invoke-virtual {v11, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_c
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_b
    invoke-static {v6, v11, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_d

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    :cond_d
    invoke-static {v12, v11, v12, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_e
    invoke-static {v3, v11, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v34

    iget-object v3, v2, LW1/b;->i:LD0/J;

    if-eqz v0, :cond_f

    const/16 v4, 0xf

    :goto_c
    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v4

    move-wide/from16 v21, v4

    goto :goto_d

    :cond_f
    const/16 v4, 0x11

    goto :goto_c

    :goto_d
    const-wide v4, 0x3ff999999999999aL    # 1.6

    if-eqz v0, :cond_10

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v8

    :goto_e
    move-wide/from16 v26, v8

    goto :goto_f

    :cond_10
    invoke-static/range {v17 .. v17}, Lp3/l;->M(I)J

    move-result-wide v8

    goto :goto_e

    :goto_f
    sget-object v23, LI0/y;->k:LI0/y;

    const/16 v30, 0x0

    const/16 v31, 0x0

    const-wide/16 v19, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v28, 0x0

    const v32, 0xffff79

    move-object/from16 v18, v3

    invoke-static/range {v18 .. v32}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v28

    iget-wide v14, v1, LW1/a;->b:J

    const/16 v27, 0x0

    const/16 v30, 0x6

    const-string v8, "AR MUSIC"

    const/4 v9, 0x0

    const-wide/16 v12, 0x0

    const/4 v3, 0x0

    move-wide/from16 v33, v14

    move-object v14, v3

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v26, 0x0

    const/16 v31, 0xc00

    const v32, 0xdffa

    move v6, v10

    move-object v3, v11

    move-wide/from16 v10, v33

    move-object/from16 v29, p2

    invoke-static/range {v8 .. v32}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    if-eqz v0, :cond_11

    const-wide v8, 0x401b333333333333L    # 6.8

    invoke-static {v8, v9}, Lp3/l;->L(D)J

    move-result-wide v8

    :goto_10
    move-wide v13, v8

    goto :goto_11

    :cond_11
    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v8

    goto :goto_10

    :goto_11
    if-eqz v0, :cond_12

    const-wide v4, 0x3ff3333333333333L    # 1.2

    :cond_12
    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v4

    move-wide/from16 v18, v4

    const/16 v22, 0x0

    const/16 v23, 0x0

    iget-object v10, v2, LW1/b;->e:LD0/J;

    const-wide/16 v11, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v20, 0x0

    const v24, 0xffff7d

    invoke-static/range {v10 .. v24}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v28

    const/16 v27, 0x0

    const/16 v30, 0x6

    const-string v8, "LIQUID SOUND SYSTEM"

    const/4 v9, 0x0

    iget-wide v10, v1, LW1/a;->d:J

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v26, 0x0

    const/16 v31, 0xc00

    const v32, 0xdffa

    move-object/from16 v29, p2

    invoke-static/range {v8 .. v32}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    :goto_12
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_13

    new-instance v2, LV1/u;

    const/4 v3, 0x0

    move/from16 v4, p3

    invoke-direct {v2, v0, v7, v4, v3}, LV1/u;-><init>(ZLjava/lang/Object;II)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final c0(Ls0/r;)Lb0/d;
    .locals 5

    invoke-static {p0}, Ls0/W;->e(Ls0/r;)Lb0/d;

    move-result-object v0

    iget v1, v0, Lb0/d;->a:F

    iget v2, v0, Lb0/d;->b:F

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v1

    invoke-interface {p0, v1, v2}, Ls0/r;->e(J)J

    move-result-wide v1

    iget v3, v0, Lb0/d;->c:F

    iget v0, v0, Lb0/d;->d:F

    invoke-static {v3, v0}, La/a;->P(FF)J

    move-result-wide v3

    invoke-interface {p0, v3, v4}, Ls0/r;->e(J)J

    move-result-wide v3

    new-instance p0, Lb0/d;

    invoke-static {v1, v2}, Lb0/c;->d(J)F

    move-result v0

    invoke-static {v1, v2}, Lb0/c;->e(J)F

    move-result v1

    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result v2

    invoke-static {v3, v4}, Lb0/c;->e(J)F

    move-result v3

    invoke-direct {p0, v0, v1, v2, v3}, Lb0/d;-><init>(FFFF)V

    return-object p0
.end method

.method public static final d(II)J
    .locals 4

    int-to-long v0, p0

    const/16 p0, 0x20

    shl-long/2addr v0, p0

    int-to-long p0, p1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final d0(LB0/n;ILA0/l;)V
    .locals 9

    new-instance v0, LL/d;

    const/16 v1, 0x10

    new-array v1, v1, [LB0/n;

    invoke-direct {v0, v1}, LL/d;-><init>([Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-virtual {p0, v1, v1, v1}, LB0/n;->g(ZZZ)Ljava/util/List;

    move-result-object p0

    :goto_0
    iget v2, v0, LL/d;->f:I

    invoke-virtual {v0, v2, p0}, LL/d;->e(ILjava/util/List;)V

    :cond_0
    :goto_1
    invoke-virtual {v0}, LL/d;->m()Z

    move-result p0

    if-eqz p0, :cond_7

    iget p0, v0, LL/d;->f:I

    add-int/lit8 p0, p0, -0x1

    invoke-virtual {v0, p0}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LB0/n;

    invoke-static {p0}, Lv0/K;->q(LB0/n;)Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, LB0/q;->i:LB0/t;

    iget-object v3, p0, LB0/n;->d:LB0/i;

    iget-object v4, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LB0/n;->c()Lu0/Z;

    move-result-object v2

    const/4 v5, 0x0

    if-eqz v2, :cond_6

    invoke-static {v2}, Ls0/W;->e(Ls0/r;)Lb0/d;

    move-result-object v6

    invoke-static {v6}, Lm0/d;->d0(Lb0/d;)LP0/i;

    move-result-object v6

    iget v7, v6, LP0/i;->a:I

    iget v8, v6, LP0/i;->c:I

    if-ge v7, v8, :cond_0

    iget v7, v6, LP0/i;->b:I

    iget v8, v6, LP0/i;->d:I

    if-lt v7, v8, :cond_2

    goto :goto_1

    :cond_2
    sget-object v7, LB0/h;->e:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_3

    move-object v3, v5

    :cond_3
    check-cast v3, LD2/e;

    sget-object v7, LB0/q;->p:LB0/t;

    invoke-virtual {v4, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_4

    goto :goto_2

    :cond_4
    move-object v5, v4

    :goto_2
    check-cast v5, LB0/g;

    if-eqz v3, :cond_5

    if-eqz v5, :cond_5

    iget-object v3, v5, LB0/g;->b:LE2/m;

    invoke-interface {v3}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const/4 v4, 0x0

    cmpl-float v3, v3, v4

    if-lez v3, :cond_5

    add-int/lit8 v3, p1, 0x1

    new-instance v4, LA0/n;

    invoke-direct {v4, p0, v3, v6, v2}, LA0/n;-><init>(LB0/n;ILP0/i;Lu0/Z;)V

    invoke-virtual {p2, v4}, LA0/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p0, v3, p2}, Landroid/support/v4/media/session/b;->d0(LB0/n;ILA0/l;)V

    goto :goto_1

    :cond_5
    invoke-virtual {p0, v1, v1, v1}, LB0/n;->g(ZZZ)Ljava/util/List;

    move-result-object p0

    goto/16 :goto_0

    :cond_6
    const-string p0, "Expected semantics node to have a coordinator."

    invoke-static {p0}, Ld1/r;->s(Ljava/lang/String;)V

    throw v5

    :cond_7
    return-void
.end method

.method public static final e(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V
    .locals 7

    const v0, 0x31f72be0

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_5

    :cond_7
    :goto_4
    iget-object v1, p0, LV1/j4;->n:LV1/F0;

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    const v1, -0x1bbb11ed

    invoke-virtual {p3, v1}, LJ/p;->V(I)V

    and-int/lit16 v0, v0, 0x3fe

    invoke-static {p0, p1, p2, p3, v0}, Lp3/l;->i(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    goto :goto_5

    :cond_8
    sget-object v1, LV1/T2;->e:LV1/T2;

    iget-object v3, p0, LV1/j4;->l:LV1/T2;

    if-ne v3, v1, :cond_9

    const v1, -0x1bbb086f

    invoke-virtual {p3, v1}, LJ/p;->V(I)V

    and-int/lit16 v0, v0, 0x3fe

    invoke-static {p0, p1, p2, p3, v0}, LE1/b;->i(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    goto :goto_5

    :cond_9
    sget-object v1, LV1/T2;->f:LV1/T2;

    if-ne v3, v1, :cond_a

    const v1, -0x1bbafeed

    invoke-virtual {p3, v1}, LJ/p;->V(I)V

    and-int/lit16 v0, v0, 0x3fe

    invoke-static {p0, p1, p2, p3, v0}, LV1/V3;->b(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    goto :goto_5

    :cond_a
    sget-object v1, LV1/T2;->g:LV1/T2;

    if-ne v3, v1, :cond_b

    const v1, -0x1bbaf50c

    invoke-virtual {p3, v1}, LJ/p;->V(I)V

    and-int/lit16 v0, v0, 0x3fe

    invoke-static {p0, p1, p2, p3, v0}, LV1/B1;->e(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    goto :goto_5

    :cond_b
    const v1, -0x1bbaedec

    invoke-virtual {p3, v1}, LJ/p;->V(I)V

    and-int/lit16 v0, v0, 0x3fe

    invoke-static {p0, p1, p2, p3, v0}, LE1/b;->j(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    :goto_5
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_c

    new-instance v6, LV1/s;

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LV1/s;-><init>(LV1/j4;LV1/S2;Lt/Z;II)V

    iput-object v6, p3, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method

.method public static final f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V
    .locals 47

    move-object/from16 v15, p6

    move/from16 v13, p7

    const v0, -0x820c83a

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v13, 0x6

    move-object/from16 v14, p0

    if-nez v0, :cond_1

    invoke-virtual {v15, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v13

    goto :goto_1

    :cond_1
    move v0, v13

    :goto_1
    and-int/lit8 v1, v13, 0x30

    move-object/from16 v12, p1

    if-nez v1, :cond_3

    invoke-virtual {v15, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, p8, 0x4

    if-eqz v1, :cond_5

    or-int/lit16 v0, v0, 0x180

    :cond_4
    move-object/from16 v3, p2

    goto :goto_4

    :cond_5
    and-int/lit16 v3, v13, 0x180

    if-nez v3, :cond_4

    move-object/from16 v3, p2

    invoke-virtual {v15, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x100

    goto :goto_3

    :cond_6
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v0, v4

    :goto_4
    and-int/lit8 v4, p8, 0x8

    if-eqz v4, :cond_8

    or-int/lit16 v0, v0, 0xc00

    :cond_7
    move/from16 v5, p3

    goto :goto_6

    :cond_8
    and-int/lit16 v5, v13, 0xc00

    if-nez v5, :cond_7

    move/from16 v5, p3

    invoke-virtual {v15, v5}, LJ/p;->h(Z)Z

    move-result v6

    if-eqz v6, :cond_9

    const/16 v6, 0x800

    goto :goto_5

    :cond_9
    const/16 v6, 0x400

    :goto_5
    or-int/2addr v0, v6

    :goto_6
    and-int/lit8 v6, p8, 0x10

    if-eqz v6, :cond_b

    or-int/lit16 v0, v0, 0x6000

    :cond_a
    move-object/from16 v7, p4

    goto :goto_8

    :cond_b
    and-int/lit16 v7, v13, 0x6000

    if-nez v7, :cond_a

    move-object/from16 v7, p4

    invoke-virtual {v15, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_c

    const/16 v8, 0x4000

    goto :goto_7

    :cond_c
    const/16 v8, 0x2000

    :goto_7
    or-int/2addr v0, v8

    :goto_8
    const/high16 v8, 0x30000

    and-int/2addr v8, v13

    move-object/from16 v11, p5

    if-nez v8, :cond_e

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_d

    const/high16 v8, 0x20000

    goto :goto_9

    :cond_d
    const/high16 v8, 0x10000

    :goto_9
    or-int/2addr v0, v8

    :cond_e
    move/from16 v25, v0

    const v0, 0x12493

    and-int v0, v25, v0

    const v8, 0x12492

    if-ne v0, v8, :cond_10

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_f

    goto :goto_a

    :cond_f
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move v4, v5

    move-object v5, v7

    move-object v7, v15

    goto/16 :goto_15

    :cond_10
    :goto_a
    const/4 v0, 0x0

    if-eqz v1, :cond_11

    move-object/from16 v26, v0

    goto :goto_b

    :cond_11
    move-object/from16 v26, v3

    :goto_b
    if-eqz v4, :cond_12

    const/16 v27, 0x1

    goto :goto_c

    :cond_12
    move/from16 v27, v5

    :goto_c
    if-eqz v6, :cond_13

    move-object v10, v0

    goto :goto_d

    :cond_13
    move-object v10, v7

    :goto_d
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LW1/b;

    sget-object v6, LV/n;->a:LV/n;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v6, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v3, 0xe

    int-to-float v1, v3

    invoke-static {v1}, Lx/e;->a(F)Lx/d;

    move-result-object v1

    invoke-static {v0, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v16

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x6

    move/from16 v17, v27

    move-object/from16 v20, p5

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    const/16 v1, 0xc

    int-to-float v4, v1

    const/16 v1, 0xb

    int-to-float v1, v1

    invoke-static {v0, v4, v1}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v1, LV/b;->n:LV/h;

    sget-object v3, Lt/i;->a:Lt/g0;

    const/16 v5, 0x30

    invoke-static {v3, v1, v15, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v3, v15, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-eqz v2, :cond_14

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_14
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_e
    sget-object v2, Lu0/j;->f:Lu0/h;

    invoke-static {v2, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    move/from16 v18, v4

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_15

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v4, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_16

    :cond_15
    invoke-static {v3, v15, v3, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v0, 0x1e

    int-to-float v0, v0

    invoke-static {v6, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    sget-object v4, Lx/e;->a:Lx/d;

    invoke-static {v0, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    iget-wide v11, v8, LW1/a;->j:J

    if-eqz v27, :cond_17

    const/high16 v4, 0x3f800000    # 1.0f

    goto :goto_f

    :cond_17
    const v4, 0x3ecccccd    # 0.4f

    :goto_f
    invoke-static {v4, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v11

    sget-object v4, Lc0/p;->a:LI0/E;

    invoke-static {v0, v11, v12, v4}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v0

    sget-object v4, LV/b;->h:LV/i;

    const/4 v12, 0x0

    invoke-static {v4, v12}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v11, v15, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_18

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_18
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_10
    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_19

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    :cond_19
    invoke-static {v11, v15, v11, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1a
    invoke-static {v3, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v10, :cond_1b

    iget-wide v0, v10, Lc0/u;->a:J

    :goto_11
    move-wide v3, v0

    const/16 v0, 0x10

    goto :goto_12

    :cond_1b
    iget-wide v0, v8, LW1/a;->h:J

    goto :goto_11

    :goto_12
    int-to-float v13, v0

    invoke-static {v6, v13}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    and-int/lit8 v0, v25, 0xe

    or-int/lit16 v9, v0, 0x1b0

    const/4 v1, 0x0

    move-object/from16 v0, p0

    move/from16 v11, v18

    const/16 v28, 0xe

    const/high16 v12, 0x3f800000    # 1.0f

    move-object/from16 v5, p6

    move/from16 v17, v13

    move-object v13, v6

    move v6, v9

    invoke-static/range {v0 .. v6}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    invoke-static {v13, v11}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v15, v1}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v1, v7, LW1/b;->j:LD0/J;

    sget-object v34, LI0/y;->i:LI0/y;

    const/16 v41, 0x0

    const/16 v42, 0x0

    const-wide/16 v30, 0x0

    const-wide/16 v32, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const v43, 0xfffffb

    move-object/from16 v29, v1

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    if-eqz v27, :cond_1c

    iget-wide v1, v8, LW1/a;->b:J

    :goto_13
    move-wide v2, v1

    goto :goto_14

    :cond_1c
    iget-wide v1, v8, LW1/a;->d:J

    goto :goto_13

    :goto_14
    invoke-static {v12}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    shr-int/lit8 v4, v25, 0x3

    and-int/lit8 v22, v4, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object v12, v8

    move-object v8, v9

    const-wide/16 v23, 0x0

    move-object/from16 v29, v10

    move-wide/from16 v9, v23

    const/4 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v44, v12

    move-object/from16 v12, v16

    move-object/from16 v45, v13

    move/from16 v46, v17

    move-wide/from16 v13, v23

    const/16 v16, 0x2

    move/from16 v15, v16

    const/16 v16, 0x0

    const/16 v17, 0x1

    const/16 v23, 0xc30

    const v24, 0xd7f8

    move-object/from16 v0, p1

    move-object/from16 v21, p6

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v0, -0x3de230a8

    move-object/from16 v7, p6

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    if-eqz v26, :cond_1d

    move-object/from16 v0, v45

    move/from16 v1, v46

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    shr-int/lit8 v0, v25, 0x6

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v6, v0, 0x1b0

    const/4 v1, 0x0

    move-object/from16 v0, v44

    iget-wide v3, v0, LW1/a;->d:J

    move-object/from16 v0, v26

    move-object/from16 v5, p6

    invoke-static/range {v0 .. v6}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :cond_1d
    const/4 v0, 0x0

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    move-object/from16 v3, v26

    move/from16 v4, v27

    move-object/from16 v5, v29

    :goto_15
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_1e

    new-instance v10, LV1/c0;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v6, p5

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/c0;-><init>(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;II)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_1e
    return-void
.end method

.method public static g(Ljava/lang/String;LD0/J;JLP0/b;LI0/k;Lr2/t;II)LD0/b;
    .locals 12

    and-int/lit8 v0, p8, 0x20

    sget-object v5, Lr2/t;->d:Lr2/t;

    if-eqz v0, :cond_0

    move-object v4, v5

    goto :goto_0

    :cond_0
    move-object/from16 v4, p6

    :goto_0
    new-instance v0, LD0/b;

    new-instance v8, LL0/d;

    move-object v1, v8

    move-object v2, p0

    move-object v3, p1

    move-object/from16 v6, p5

    move-object/from16 v7, p4

    invoke-direct/range {v1 .. v7}, LL0/d;-><init>(Ljava/lang/String;LD0/J;Ljava/util/List;Ljava/util/List;LI0/k;LP0/b;)V

    const/4 v9, 0x0

    move-object v6, v0

    move-object v7, v8

    move/from16 v8, p7

    move-wide v10, p2

    invoke-direct/range {v6 .. v11}, LD0/b;-><init>(LL0/d;IZJ)V

    return-object v0
.end method

.method public static final h(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 39

    move-object/from16 v0, p0

    move-object/from16 v11, p1

    move-object/from16 v10, p2

    move/from16 v9, p3

    const v1, 0x5626e93b

    invoke-virtual {v10, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v9, 0x6

    const/4 v2, 0x4

    if-nez v1, :cond_1

    invoke-virtual {v10, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v9

    goto :goto_1

    :cond_1
    move v1, v9

    :goto_1
    and-int/lit8 v3, v9, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v1, v3

    :cond_3
    move v8, v1

    and-int/lit8 v1, v8, 0x13

    const/16 v12, 0x12

    if-ne v1, v12, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move v13, v9

    move-object v12, v11

    move-object v11, v10

    goto/16 :goto_c

    :cond_5
    :goto_3
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v10, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v14, v1

    check-cast v14, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v10, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v13, v1

    check-cast v13, LW1/b;

    iget-object v15, v0, LV1/j4;->D:Ljava/lang/Boolean;

    sget-object v6, LV/n;->a:LV/n;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v6, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    new-instance v4, Lt/M;

    const/4 v5, 0x3

    const/4 v12, 0x5

    invoke-direct {v4, v5, v12}, Lt/M;-><init>(II)V

    invoke-static {v3, v4}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v3

    const/16 v4, 0xe

    int-to-float v4, v4

    const/16 v5, 0xa

    int-to-float v5, v5

    int-to-float v2, v2

    invoke-static {v3, v4, v2, v5, v2}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->n:LV/h;

    sget-object v4, Lt/i;->a:Lt/g0;

    const/16 v5, 0x30

    invoke-static {v4, v3, v10, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v10, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v10, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v1, v10, LJ/p;->O:Z

    if-eqz v1, :cond_6

    invoke-virtual {v10, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v10, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v10, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v10, LJ/p;->O:Z

    if-nez v9, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v9, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    invoke-static {v5, v10, v5, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v10, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0x6291a7f3

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v9, LJ/l;->a:LJ/W;

    if-nez v2, :cond_9

    if-ne v5, v9, :cond_a

    :cond_9
    new-instance v5, LV1/f;

    const/16 v2, 0x8

    invoke-direct {v5, v11, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v5, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v10, v2}, LJ/p;->q(Z)V

    move/from16 v37, v8

    const/4 v8, 0x1

    const/4 v2, 0x6

    invoke-static {v8, v5, v10, v2}, Landroid/support/v4/media/session/b;->c(ZLD2/a;LJ/p;I)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v5}, Lt/f0;->c(F)LV/q;

    move-result-object v5

    invoke-static {v10, v5}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v5, Lx/e;->a:Lx/d;

    invoke-static {v6, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v8

    iget-boolean v2, v14, LW1/a;->a:Z

    if-eqz v2, :cond_b

    move-object v2, v5

    move-object/from16 v18, v6

    sget-wide v5, Lc0/u;->d:J

    move-object/from16 v38, v9

    const v9, 0x3d75c28f    # 0.06f

    :goto_5
    invoke-static {v9, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    goto :goto_6

    :cond_b
    move-object v2, v5

    move-object/from16 v18, v6

    move-object/from16 v38, v9

    sget-wide v5, Lc0/u;->d:J

    const v9, 0x3f0ccccd    # 0.55f

    goto :goto_5

    :goto_6
    sget-object v9, Lc0/p;->a:LI0/E;

    invoke-static {v8, v5, v6, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/16 v6, 0x9

    int-to-float v6, v6

    const/4 v8, 0x5

    int-to-float v8, v8

    invoke-static {v5, v6, v8}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v5

    const/4 v6, 0x6

    int-to-float v8, v6

    invoke-static {v8}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    const/16 v11, 0x36

    invoke-static {v6, v3, v10, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v6, v10, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v10, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v16, v13

    iget-boolean v13, v10, LJ/p;->O:Z

    if-eqz v13, :cond_c

    invoke-virtual {v10, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_c
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_7
    invoke-static {v1, v10, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v10, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v10, LJ/p;->O:Z

    if-nez v1, :cond_d

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    :cond_d
    invoke-static {v6, v10, v6, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_e
    invoke-static {v0, v10, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v15, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_f

    const v1, -0x707dc8ce

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    const/4 v6, 0x0

    iget-wide v1, v14, LW1/a;->k:J

    const/16 v5, 0x30

    const/4 v7, 0x0

    move v3, v8

    move-object/from16 v4, p2

    move-object/from16 v11, v18

    invoke-static/range {v1 .. v6}, LV1/C0;->o(JFLJ/p;II)V

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    goto :goto_8

    :cond_f
    move-object/from16 v11, v18

    const/4 v7, 0x0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v15, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    const v1, -0x707dc1ed

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    invoke-static {v11, v8}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v1, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    iget-wide v2, v14, LW1/a;->l:J

    invoke-static {v1, v2, v3, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    invoke-static {v1, v10, v7}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    goto :goto_8

    :cond_10
    const v1, -0x707db72d

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    invoke-static {v11, v8}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v1, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    iget-wide v2, v14, LW1/a;->d:J

    invoke-static {v1, v2, v3, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    invoke-static {v1, v10, v7}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    :goto_8
    invoke-static {v15, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    const-string v0, "Live"

    :goto_9
    move-object v12, v0

    move-object/from16 v1, v16

    goto :goto_a

    :cond_11
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v15, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    const-string v0, "Offline"

    goto :goto_9

    :cond_12
    const-string v0, "\u2026"

    goto :goto_9

    :goto_a
    iget-object v15, v1, LW1/b;->e:LD0/J;

    const-wide/high16 v0, 0x4021000000000000L    # 8.5

    invoke-static {v0, v1}, Lp3/l;->L(D)J

    move-result-wide v18

    const-wide v0, 0x3fe999999999999aL    # 0.8

    invoke-static {v0, v1}, Lp3/l;->L(D)J

    move-result-wide v23

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v25, 0x0

    const v29, 0xffff7d

    invoke-static/range {v15 .. v29}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v0

    const/16 v31, 0x0

    const/16 v34, 0x0

    const/4 v13, 0x0

    iget-wide v1, v14, LW1/a;->c:J

    move-object v3, v14

    move-wide v14, v1

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v35, 0x0

    const v36, 0xfffa

    const/16 v1, 0x12

    move-object/from16 v32, v0

    move-object/from16 v33, p2

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v10, v0}, LJ/p;->q(Z)V

    invoke-static {v11, v8}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v10, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Lm0/d;->V()Li0/f;

    move-result-object v12

    const/16 v2, 0x24

    int-to-float v2, v2

    int-to-float v1, v1

    const v4, 0x62922c53

    invoke-virtual {v10, v4}, LJ/p;->V(I)V

    move-object/from16 v9, p1

    invoke-virtual {v10, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_13

    move-object/from16 v4, v38

    if-ne v5, v4, :cond_14

    goto :goto_b

    :cond_13
    move-object/from16 v4, v38

    :goto_b
    new-instance v5, LV1/f;

    const/16 v6, 0x9

    invoke-direct {v5, v9, v6}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v13, v5

    check-cast v13, LD2/a;

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    new-instance v5, Lc0/u;

    iget-wide v14, v3, LW1/a;->c:J

    invoke-direct {v5, v14, v15}, Lc0/u;-><init>(J)V

    const/16 v17, 0x0

    const/16 v21, 0x0

    const/4 v14, 0x0

    const-string v15, "Settings"

    const/16 v16, 0x0

    const v23, 0x30d80c00

    const/16 v24, 0x34

    move/from16 v18, v2

    move/from16 v19, v1

    move-object/from16 v20, v5

    move-object/from16 v22, p2

    invoke-static/range {v12 .. v24}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v1, 0x2

    int-to-float v1, v1

    invoke-static {v11, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {p0 .. p0}, LG2/a;->u(LV1/j4;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v1

    const/16 v2, 0x22

    int-to-float v3, v2

    const-wide/high16 v5, 0x4023000000000000L    # 9.5

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v12

    const v2, 0x629258f6

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    invoke-virtual {v10, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_15

    if-ne v5, v4, :cond_16

    :cond_15
    new-instance v5, LV1/f;

    const/16 v2, 0xa

    invoke-direct {v5, v9, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object/from16 v20, v5

    check-cast v20, LD2/a;

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v17, 0x0

    const/16 v21, 0x7

    move-object/from16 v16, v11

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v4

    and-int/lit8 v2, v37, 0x70

    const v5, 0x30180

    or-int v11, v2, v5

    const/16 v14, 0x10

    const/4 v5, 0x0

    move-object/from16 v2, p1

    move-wide v6, v12

    move-object/from16 v8, p2

    move/from16 v13, p3

    move-object v12, v9

    move v9, v11

    move-object v11, v10

    move v10, v14

    invoke-static/range {v1 .. v10}, Lp3/d;->j(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJLJ/p;II)V

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    :goto_c
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_17

    new-instance v1, LV1/g;

    const/4 v2, 0x3

    move-object/from16 v3, p0

    invoke-direct {v1, v3, v12, v13, v2}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_17
    return-void
.end method

.method public static final i(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    const-string v1, "state"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "vm"

    invoke-static {v1, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x581d37bc

    invoke-virtual {v15, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v14, 0x6

    const/4 v2, 0x4

    if-nez v1, :cond_2

    and-int/lit8 v1, v14, 0x8

    if-nez v1, :cond_0

    invoke-virtual {v15, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_0

    :cond_0
    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_0
    if-eqz v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    :goto_1
    or-int/2addr v1, v14

    goto :goto_2

    :cond_2
    move v1, v14

    :goto_2
    and-int/lit8 v4, v14, 0x30

    if-nez v4, :cond_5

    and-int/lit8 v4, v14, 0x40

    if-nez v4, :cond_3

    invoke-virtual {v15, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_3

    :cond_3
    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    :goto_3
    if-eqz v4, :cond_4

    const/16 v4, 0x20

    goto :goto_4

    :cond_4
    const/16 v4, 0x10

    :goto_4
    or-int/2addr v1, v4

    :cond_5
    and-int/lit8 v4, v1, 0x13

    const/16 v6, 0x12

    if-ne v4, v6, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move v3, v14

    move-object v1, v15

    goto/16 :goto_f

    :cond_7
    :goto_5
    iget-boolean v4, v0, LV1/j4;->w:Z

    if-nez v4, :cond_9

    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_8

    new-instance v2, LV1/g;

    const/16 v3, 0xb

    invoke-direct {v2, v0, v8, v14, v3}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_8
    return-void

    :cond_9
    sget-object v7, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LW1/a;

    sget-object v9, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v9}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LW1/b;

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v10

    const v11, -0x7d5cb7a1

    invoke-virtual {v15, v11}, LJ/p;->V(I)V

    invoke-virtual {v15, v4}, LJ/p;->h(Z)Z

    move-result v11

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    sget-object v13, LJ/l;->a:LJ/W;

    if-nez v11, :cond_a

    if-ne v12, v13, :cond_b

    :cond_a
    sget-object v11, LJ/W;->i:LJ/W;

    const-string v12, ""

    invoke-static {v12, v11}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v12

    invoke-virtual {v15, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    move-object v11, v12

    check-cast v11, LJ/c0;

    const/4 v12, 0x0

    const v6, -0x7d5cad7c

    invoke-static {v15, v12, v6}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v13, :cond_c

    new-instance v6, La0/p;

    invoke-direct {v6}, La0/p;-><init>()V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    check-cast v6, La0/p;

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    const v3, -0x7d5ca3c7

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v1, 0xe

    const/4 v5, 0x1

    if-eq v3, v2, :cond_e

    and-int/lit8 v2, v1, 0x8

    if-eqz v2, :cond_d

    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    goto :goto_6

    :cond_d
    move v2, v12

    goto :goto_7

    :cond_e
    :goto_6
    move v2, v5

    :goto_7
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_f

    if-ne v3, v13, :cond_10

    :cond_f
    new-instance v3, LV1/U2;

    const/4 v2, 0x0

    invoke-direct {v3, v0, v6, v2}, LV1/U2;-><init>(LV1/j4;La0/p;Lu2/d;)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    check-cast v3, LD2/e;

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    invoke-static {v3, v15, v4}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, -0x7d5c7117

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    and-int/lit8 v2, v1, 0x70

    const/16 v3, 0x20

    if-eq v2, v3, :cond_12

    and-int/lit8 v3, v1, 0x40

    if-eqz v3, :cond_11

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_11

    goto :goto_8

    :cond_11
    move v3, v12

    goto :goto_9

    :cond_12
    :goto_8
    move v3, v5

    :goto_9
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_13

    if-ne v4, v13, :cond_14

    :cond_13
    new-instance v4, LV1/c1;

    const/16 v3, 0x11

    invoke-direct {v4, v8, v3}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    check-cast v4, LD2/a;

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    invoke-static {v12, v4, v15, v12, v5}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    sget-object v3, LV/n;->a:LV/n;

    move-object/from16 v18, v6

    iget-wide v5, v7, LW1/a;->u:J

    sget-object v4, Lc0/p;->a:LI0/E;

    sget-object v12, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v12, v5, v6, v4}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v19

    const v4, -0x7d5c5c72

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v13, :cond_15

    new-instance v4, Ls/i;

    invoke-direct {v4}, Ls/i;-><init>()V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    move-object/from16 v20, v4

    check-cast v20, Ls/i;

    const/4 v4, 0x0

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    const v4, -0x7d5c54f7

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    const/16 v4, 0x20

    if-eq v2, v4, :cond_17

    and-int/lit8 v1, v1, 0x40

    if-eqz v1, :cond_16

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto :goto_a

    :cond_16
    const/4 v1, 0x0

    goto :goto_b

    :cond_17
    :goto_a
    const/4 v1, 0x1

    :goto_b
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_18

    if-ne v2, v13, :cond_19

    :cond_18
    new-instance v2, LV1/c1;

    const/16 v1, 0x12

    invoke-direct {v2, v8, v1}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    move-object/from16 v23, v2

    check-cast v23, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x1c

    invoke-static/range {v19 .. v24}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v1

    invoke-static {v1}, Lt/b;->h(LV/q;)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->h:LV/i;

    const/4 v4, 0x0

    invoke-static {v2, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v4, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v12, v15, LJ/p;->O:Z

    if-eqz v12, :cond_1a

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_1a
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_c
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_1b

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1c

    :cond_1b
    invoke-static {v4, v15, v4, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1c
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/16 v2, 0x1d6

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v1

    const/16 v2, 0x18

    if-eqz v10, :cond_1d

    const/16 v3, 0xe

    int-to-float v3, v3

    goto :goto_d

    :cond_1d
    int-to-float v3, v2

    :goto_d
    const/4 v4, 0x0

    const/4 v5, 0x2

    invoke-static {v1, v3, v4, v5}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v19

    const v1, -0x3eb6dad3

    invoke-virtual {v15, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v13, :cond_1e

    new-instance v1, Ls/i;

    invoke-direct {v1}, Ls/i;-><init>()V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    move-object/from16 v20, v1

    check-cast v20, Ls/i;

    const v1, -0x3eb6d377

    const/4 v3, 0x0

    invoke-static {v15, v3, v1}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v13, :cond_1f

    new-instance v1, LF1/e;

    const/4 v3, 0x5

    invoke-direct {v1, v3}, LF1/e;-><init>(I)V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1f
    move-object/from16 v23, v1

    check-cast v23, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x1c

    invoke-static/range {v19 .. v24}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v12

    const/16 v1, 0x1e

    int-to-float v13, v1

    if-eqz v10, :cond_20

    const/16 v1, 0x12

    int-to-float v1, v1

    goto :goto_e

    :cond_20
    int-to-float v1, v2

    :goto_e
    new-instance v10, Lt/Z;

    invoke-direct {v10, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    int-to-float v6, v2

    new-instance v5, LV1/O0;

    const/16 v16, 0x4

    move-object v1, v5

    move-object v2, v9

    move-object v3, v7

    move-object/from16 v4, p1

    move-object v7, v5

    const/4 v9, 0x1

    move-object v5, v11

    move/from16 v17, v6

    move-object/from16 v6, v18

    move-object v11, v7

    move/from16 v7, v16

    invoke-direct/range {v1 .. v7}, LV1/O0;-><init>(Ljava/lang/Object;Ljava/lang/Object;LV1/S2;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v1, -0x105022ed

    invoke-static {v1, v11, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const/16 v2, 0x10

    const/4 v3, 0x0

    const v16, 0x30c30

    move v4, v9

    move-object v9, v12

    move-object v5, v10

    move v10, v13

    move-object v11, v5

    move/from16 v12, v17

    move v13, v3

    move v3, v14

    move-object v14, v1

    move-object v1, v15

    move-object/from16 v15, p2

    move/from16 v17, v2

    invoke-static/range {v9 .. v17}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v1, v4}, LJ/p;->q(Z)V

    :goto_f
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_21

    new-instance v2, LV1/g;

    const/16 v4, 0xe

    invoke-direct {v2, v0, v8, v3, v4}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_21
    return-void
.end method

.method public static final j(LV1/j4;LJ/p;I)V
    .locals 16

    move-object/from16 v6, p0

    move-object/from16 v15, p1

    move/from16 v14, p2

    const v0, 0x3d55bb4d

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    const/4 v1, 0x2

    const/4 v2, 0x4

    if-nez v0, :cond_1

    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v0, v0, 0x3

    if-ne v0, v1, :cond_3

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    move v2, v14

    goto :goto_3

    :cond_3
    :goto_2
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LW1/b;

    iget-object v1, v6, LV1/j4;->D:Ljava/lang/Boolean;

    sget-object v0, LV/n;->a:LV/n;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v0, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v7

    const/16 v0, 0x12

    int-to-float v8, v0

    const/16 v0, 0xc

    int-to-float v0, v0

    const/16 v5, 0x9

    int-to-float v5, v5

    new-instance v9, Lt/Z;

    invoke-direct {v9, v0, v5, v0, v5}, Lt/Z;-><init>(FFFF)V

    int-to-float v10, v2

    new-instance v11, LV1/p;

    const/4 v5, 0x2

    move-object v0, v11

    move-object v2, v3

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, LV1/p;-><init>(Ljava/lang/Object;LW1/a;Ljava/lang/Object;LW1/b;I)V

    const v0, -0x36c097a2

    invoke-static {v0, v11, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v12

    const/16 v0, 0x10

    const/4 v11, 0x0

    const v1, 0x30db6

    move-object/from16 v13, p1

    move v2, v14

    move v14, v1

    move v15, v0

    invoke-static/range {v7 .. v15}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_3
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, LV1/w;

    const/4 v3, 0x1

    invoke-direct {v1, v6, v2, v3}, LV1/w;-><init>(Ljava/lang/Object;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_4
    return-void
.end method

.method public static final k(JJ)Lb0/d;
    .locals 5

    new-instance v0, Lb0/d;

    invoke-static {p0, p1}, Lb0/c;->d(J)F

    move-result v1

    invoke-static {p0, p1}, Lb0/c;->e(J)F

    move-result v2

    invoke-static {p0, p1}, Lb0/c;->d(J)F

    move-result v3

    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result v4

    add-float/2addr v4, v3

    invoke-static {p0, p1}, Lb0/c;->e(J)F

    move-result p0

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result p1

    add-float/2addr p1, p0

    invoke-direct {v0, v1, v2, v4, p1}, Lb0/d;-><init>(FFFF)V

    return-object v0
.end method

.method public static final l(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 47

    move-object/from16 v0, p0

    move-object/from16 v11, p1

    move-object/from16 v10, p2

    move/from16 v9, p3

    const/4 v13, 0x3

    const/16 v14, 0x30

    const/4 v8, 0x0

    const/16 v7, 0xe

    const v1, -0x757bc795

    invoke-virtual {v10, v1}, LJ/p;->X(I)LJ/p;

    const/4 v6, 0x6

    and-int/lit8 v1, v9, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v10, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v9

    goto :goto_1

    :cond_1
    move v1, v9

    :goto_1
    and-int/lit8 v2, v9, 0x30

    if-nez v2, :cond_3

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    move/from16 v25, v1

    and-int/lit8 v1, v25, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v0, v10

    goto/16 :goto_1b

    :cond_5
    :goto_3
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v10, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v10, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/b;

    iget-object v3, v0, LV1/j4;->e:Ljava/util/Map;

    iget-object v5, v0, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v19, v3

    check-cast v19, Lcom/ar/music/app/data/Track;

    iget-object v3, v0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v3}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v20

    sget-object v5, LV/n;->a:LV/n;

    const/16 v3, 0x11a

    int-to-float v3, v3

    invoke-static {v5, v3}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-static {v3, v14}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v3

    sget-object v22, Lt/m0;->u:Ljava/util/WeakHashMap;

    invoke-static/range {p2 .. p2}, Lt/g0;->f(LJ/p;)Lt/m0;

    move-result-object v14

    sget-object v23, Lt/o0;->a:Lt0/g;

    new-instance v12, LC/f0;

    iget-object v14, v14, Lt/m0;->g:Lt/a;

    invoke-direct {v12, v13, v14}, LC/f0;-><init>(ILjava/lang/Object;)V

    invoke-static {v3, v12}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v3

    int-to-float v12, v7

    const/16 v14, 0x8

    int-to-float v14, v14

    invoke-static {v3, v12, v14}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    sget-object v7, Lt/i;->c:Lt/c;

    sget-object v13, LV/b;->p:LV/g;

    invoke-static {v7, v13, v10, v8}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v15

    iget v4, v10, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v10, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v29, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v30, v1

    iget-boolean v1, v10, LJ/p;->O:Z

    if-eqz v1, :cond_6

    invoke-virtual {v10, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v10, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v15, Lu0/j;->e:Lu0/h;

    invoke-static {v15, v10, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    move-object/from16 v31, v2

    iget-boolean v2, v10, LJ/p;->O:Z

    if-nez v2, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v2, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    :cond_7
    invoke-static {v4, v10, v4, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v10, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v5}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v3

    invoke-static/range {p2 .. p2}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v4

    invoke-static {v3, v4}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v7, v13, v10, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v7

    iget v4, v10, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v10, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v33, v13

    iget-boolean v13, v10, LJ/p;->O:Z

    if-eqz v13, :cond_9

    invoke-virtual {v10, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_9
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_5
    invoke-static {v1, v10, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v15, v10, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v10, LJ/p;->O:Z

    if-nez v1, :cond_a

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    :cond_a
    invoke-static {v4, v10, v4, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_b
    invoke-static {v2, v10, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, -0x3341ed3e

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v9, LJ/l;->a:LJ/W;

    if-nez v1, :cond_c

    if-ne v2, v9, :cond_d

    :cond_c
    new-instance v2, LV1/f;

    const/16 v1, 0xb

    invoke-direct {v2, v11, v1}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v2, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    const/4 v6, 0x6

    invoke-static {v1, v2, v10, v6}, Landroid/support/v4/media/session/b;->c(ZLD2/a;LJ/p;I)V

    const/16 v1, 0x14

    int-to-float v1, v1

    invoke-static {v5, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v15, 0xa

    int-to-float v13, v15

    const/4 v8, 0x0

    const/4 v4, 0x2

    invoke-static {v5, v13, v8, v4}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v2

    const-string v1, "Listen"

    const/4 v3, 0x0

    const/16 v7, 0x36

    const/16 v27, 0x4

    move-object/from16 v37, v30

    move-object/from16 v38, v31

    const/16 v15, 0x12

    move v15, v4

    move-object/from16 v4, p2

    move-object v15, v5

    const/4 v8, 0x4

    move v5, v7

    move v7, v6

    move/from16 v6, v27

    invoke-static/range {v1 .. v6}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v6, 0x7

    int-to-float v5, v6

    invoke-static {v15, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const v1, -0x3341d196

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    sget-object v1, LV1/T2;->j:Lx2/a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LE2/b;

    const/4 v2, 0x5

    invoke-direct {v4, v2, v1}, LE2/b;-><init>(ILjava/lang/Object;)V

    :goto_6
    invoke-virtual {v4}, LE2/b;->hasNext()Z

    move-result v1

    const/4 v3, 0x1

    const/16 v32, 0x0

    iget-object v2, v0, LV1/j4;->n:LV1/F0;

    if-eqz v1, :cond_12

    invoke-virtual {v4}, LE2/b;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/T2;

    invoke-static {v1}, Landroid/support/v4/media/session/b;->V(LV1/T2;)Li0/f;

    move-result-object v27

    if-nez v2, :cond_e

    iget-object v2, v0, LV1/j4;->l:LV1/T2;

    if-ne v2, v1, :cond_e

    goto :goto_7

    :cond_e
    const/4 v3, 0x0

    :goto_7
    sget-object v2, LV1/T2;->g:LV1/T2;

    if-ne v1, v2, :cond_f

    if-lez v20, :cond_f

    invoke-static/range {v20 .. v20}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v32, v2

    :cond_f
    const v2, -0x7208d027

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v10, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v28

    or-int v2, v2, v28

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_11

    if-ne v6, v9, :cond_10

    goto :goto_8

    :cond_10
    const/4 v2, 0x0

    goto :goto_9

    :cond_11
    :goto_8
    new-instance v6, LV1/z;

    const/4 v2, 0x0

    invoke-direct {v6, v11, v1, v2}, LV1/z;-><init>(LV1/S2;LV1/T2;I)V

    invoke-virtual {v10, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_9
    check-cast v6, LD2/a;

    invoke-virtual {v10, v2}, LJ/p;->q(Z)V

    iget-object v2, v1, LV1/T2;->d:Ljava/lang/String;

    const/16 v30, 0x0

    move-object/from16 v1, v27

    move-object/from16 v27, v4

    move-object/from16 v4, v32

    move/from16 v39, v5

    move-object v5, v6

    const/16 v35, 0x7

    move-object/from16 v6, p2

    const/16 v24, 0xe

    move/from16 v7, v30

    invoke-static/range {v1 .. v7}, Landroid/support/v4/media/session/b;->n(Li0/f;Ljava/lang/String;ZLjava/lang/String;LD2/a;LJ/p;I)V

    move-object/from16 v4, v27

    move/from16 v6, v35

    move/from16 v5, v39

    const/4 v7, 0x6

    goto :goto_6

    :cond_12
    move/from16 v39, v5

    move/from16 v35, v6

    const/4 v1, 0x0

    const/16 v24, 0xe

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    invoke-static {v15, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v10, v4}, Lt/b;->b(LJ/p;LV/q;)V

    int-to-float v7, v8

    const/4 v4, 0x0

    const/4 v6, 0x2

    invoke-static {v15, v7, v4, v6}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v5

    const/4 v8, 0x6

    invoke-static {v8, v1, v10, v5}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-static {v15, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v15, v13, v4, v6}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v4

    const-string v1, "Your collection"

    const/4 v5, 0x0

    const/16 v12, 0x36

    const/16 v17, 0x4

    move-object/from16 v40, v2

    move-object v2, v4

    move v4, v3

    move-object v3, v5

    move v5, v4

    move-object/from16 v4, p2

    move v5, v12

    move/from16 v36, v6

    move/from16 v6, v17

    invoke-static/range {v1 .. v6}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    move/from16 v1, v39

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v1

    invoke-static/range {v20 .. v20}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v12, v37

    iget-wide v4, v12, LW1/a;->h:J

    new-instance v6, Lc0/u;

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    const v2, -0x334172f7    # -9.990356E7f

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_13

    if-ne v4, v9, :cond_14

    :cond_13
    new-instance v4, LV1/f;

    const/16 v2, 0xc

    invoke-direct {v4, v11, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v5, v4

    check-cast v5, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v10, v4}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const-string v2, "Liked Songs"

    const/16 v20, 0x30

    move/from16 v27, v4

    move-object v4, v6

    move-object/from16 v6, p2

    move/from16 v41, v7

    move/from16 v7, v20

    move-object/from16 v37, v12

    const/4 v12, 0x4

    move/from16 v8, v17

    invoke-static/range {v1 .. v8}, Landroid/support/v4/media/session/b;->m(Li0/f;Ljava/lang/String;Ljava/lang/String;Lc0/u;LD2/a;LJ/p;II)V

    invoke-static {}, LG2/a;->y()Li0/f;

    move-result-object v1

    const v2, -0x33416133    # -9.9939944E7f

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_15

    if-ne v3, v9, :cond_16

    :cond_15
    new-instance v3, LV1/f;

    invoke-direct {v3, v11, v12}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object v5, v3

    check-cast v5, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v10, v12}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-string v2, "Offline"

    const/16 v7, 0x1b0

    const/16 v8, 0x8

    move-object/from16 v6, p2

    invoke-static/range {v1 .. v8}, Landroid/support/v4/media/session/b;->m(Li0/f;Ljava/lang/String;Ljava/lang/String;Lc0/u;LD2/a;LJ/p;II)V

    const v1, -0x33415246    # -9.997051E7f

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    iget-object v1, v0, LV1/j4;->f:Ljava/util/List;

    const/4 v2, 0x3

    invoke-static {v1, v2}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_a
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v1}, Lcom/ar/music/app/data/UserPlaylist;->getPaletteKey()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/ar/music/app/data/ModelsKt;->paletteFor(Ljava/lang/String;)Lcom/ar/music/app/data/Palette;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v3

    move-object/from16 v8, v40

    if-eqz v8, :cond_17

    iget-object v2, v8, LV1/F0;->a:Ljava/lang/String;

    goto :goto_b

    :cond_17
    move-object/from16 v2, v32

    :goto_b
    const-string v5, "userPlaylist"

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_18

    iget-object v2, v8, LV1/F0;->b:Ljava/lang/String;

    invoke-virtual {v1}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_18

    const/4 v5, 0x1

    goto :goto_c

    :cond_18
    move v5, v12

    :goto_c
    invoke-virtual {v1}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    const v7, -0x72085a74

    invoke-virtual {v10, v7}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v10, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v18

    or-int v7, v7, v18

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v7, :cond_1a

    if-ne v12, v9, :cond_19

    goto :goto_d

    :cond_19
    const/4 v7, 0x0

    goto :goto_e

    :cond_1a
    :goto_d
    new-instance v12, LV1/r;

    const/4 v7, 0x0

    invoke-direct {v12, v11, v1, v7}, LV1/r;-><init>(LV1/S2;Lcom/ar/music/app/data/UserPlaylist;I)V

    invoke-virtual {v10, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_e
    check-cast v12, LD2/a;

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    move-object v1, v2

    move v2, v6

    move-object v6, v12

    move-object/from16 v7, p2

    move-object v12, v8

    move/from16 v8, v18

    invoke-static/range {v1 .. v8}, Landroid/support/v4/media/session/b;->o(Ljava/lang/String;IJZLD2/a;LJ/p;I)V

    move-object/from16 v40, v12

    const/4 v12, 0x0

    goto/16 :goto_a

    :cond_1b
    move v1, v12

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->D()Li0/f;

    move-result-object v1

    const v2, -0x33412239    # -1.0006892E8f

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1c

    if-ne v3, v9, :cond_1d

    :cond_1c
    new-instance v3, LV1/f;

    const/4 v2, 0x5

    invoke-direct {v3, v11, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    move-object v5, v3

    check-cast v5, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v10, v2}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-string v2, "New playlist"

    const/16 v7, 0x1b0

    const/16 v8, 0x8

    move-object/from16 v6, p2

    invoke-static/range {v1 .. v8}, Landroid/support/v4/media/session/b;->m(Li0/f;Ljava/lang/String;Ljava/lang/String;Lc0/u;LD2/a;LJ/p;II)V

    invoke-static {v15, v13}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v8, 0x1

    invoke-virtual {v10, v8}, LJ/p;->q(Z)V

    const v1, 0x4dcfcab9    # 4.3577117E8f

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    if-eqz v19, :cond_1e

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v26

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v27, 0x0

    const/16 v31, 0x7

    move/from16 v30, v14

    invoke-static/range {v26 .. v31}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v1

    and-int/lit8 v2, v25, 0xe

    or-int/lit16 v2, v2, 0x180

    and-int/lit8 v3, v25, 0x70

    or-int/2addr v2, v3

    invoke-static {v0, v11, v1, v10, v2}, Lm0/d;->f(LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    :cond_1e
    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    and-int/lit8 v1, v25, 0xe

    invoke-static {v0, v10, v1}, Landroid/support/v4/media/session/b;->j(LV1/j4;LJ/p;I)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v15, v14, v10, v15, v1}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->n:LV/h;

    sget-object v4, Lt/i;->a:Lt/g0;

    const/16 v5, 0x30

    invoke-static {v4, v3, v10, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v10, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v10, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v13, Lu0/k;->c:Lu0/j;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v1, v10, LJ/p;->O:Z

    if-eqz v1, :cond_1f

    invoke-virtual {v10, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_1f
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_f
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v10, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v10, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v10, LJ/p;->O:Z

    if-nez v5, :cond_20

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v5, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_21

    :cond_20
    invoke-static {v7, v10, v7, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_21
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v10, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lm0/d;->V()Li0/f;

    move-result-object v2

    const/16 v5, 0x26

    int-to-float v5, v5

    const/16 v7, 0x12

    int-to-float v7, v7

    move-object/from16 v16, v12

    const v12, -0x3340e7de

    invoke-virtual {v10, v12}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    move-object/from16 v17, v13

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_22

    if-ne v13, v9, :cond_23

    :cond_22
    new-instance v13, LV1/f;

    const/4 v12, 0x6

    invoke-direct {v13, v11, v12}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_23
    check-cast v13, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v10, v12}, LJ/p;->q(Z)V

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v18, 0x0

    const-string v19, "Settings"

    const/16 v24, 0x0

    const/16 v26, 0x0

    const v27, 0xd80c00

    const/16 v28, 0x334

    move-object/from16 v43, v16

    move-object/from16 v42, v37

    move-object v12, v2

    move-object/from16 v0, v17

    move-object/from16 v2, v33

    move-object/from16 v30, v8

    move v2, v14

    const/16 v8, 0x30

    const/high16 v29, 0x3f800000    # 1.0f

    move-object/from16 v14, v18

    move-object v8, v15

    const/16 v34, 0xa

    move-object/from16 v15, v19

    move/from16 v16, v24

    move/from16 v17, v26

    move/from16 v18, v5

    move/from16 v19, v7

    move/from16 v21, v23

    move-object/from16 v22, p2

    move/from16 v23, v27

    move/from16 v24, v28

    invoke-static/range {v12 .. v24}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-static {v8, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v10, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v29 .. v29}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    const/16 v5, 0x10

    int-to-float v5, v5

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {v2, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v12

    const v2, -0x3340c33b

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    invoke-virtual {v10, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_24

    if-ne v5, v9, :cond_25

    :cond_24
    new-instance v5, LV1/f;

    const/4 v2, 0x7

    invoke-direct {v5, v11, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_25
    move-object/from16 v16, v5

    check-cast v16, LD2/a;

    const/4 v9, 0x0

    invoke-virtual {v10, v9}, LJ/p;->q(Z)V

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/4 v13, 0x0

    const/16 v17, 0x7

    invoke-static/range {v12 .. v17}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v2

    move/from16 v5, v41

    invoke-static {v2, v5, v5}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    const/16 v5, 0x30

    invoke-static {v4, v3, v10, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v10, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v10, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v7, v10, LJ/p;->O:Z

    if-eqz v7, :cond_26

    invoke-virtual {v10, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_26
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_10
    invoke-static {v1, v10, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v10, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v10, LJ/p;->O:Z

    if-nez v3, :cond_27

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_28

    :cond_27
    move-object/from16 v12, v43

    goto :goto_11

    :cond_28
    move-object/from16 v13, v30

    move-object/from16 v12, v43

    goto :goto_12

    :goto_11
    invoke-static {v4, v10, v4, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v13, v30

    :goto_12
    invoke-static {v13, v10, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {p0 .. p0}, LG2/a;->u(LV1/j4;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v2

    const/16 v3, 0x22

    int-to-float v3, v3

    invoke-static/range {v34 .. v34}, Lp3/l;->M(I)J

    move-result-wide v14

    const v4, 0x30180

    and-int/lit8 v5, v25, 0x70

    or-int v16, v5, v4

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v17, 0x18

    move-object v7, v1

    move-object v1, v2

    move-object/from16 v44, v33

    move-object/from16 v2, p1

    move-object/from16 v46, v6

    move-object/from16 v45, v7

    move-wide v6, v14

    move-object v15, v13

    const/4 v14, 0x1

    move-object v13, v8

    move-object/from16 v8, p2

    move v14, v9

    move/from16 v9, v16

    move-object v14, v10

    move/from16 v10, v17

    invoke-static/range {v1 .. v10}, Lp3/d;->j(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJLJ/p;II)V

    const/16 v1, 0x9

    int-to-float v1, v1

    invoke-static {v13, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v14, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v29 .. v29}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    sget-object v2, Lt/i;->c:Lt/c;

    move-object/from16 v3, v44

    const/4 v4, 0x0

    invoke-static {v2, v3, v14, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v14, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v14, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v5, v14, LJ/p;->O:Z

    if-eqz v5, :cond_29

    invoke-virtual {v14, v0}, LJ/p;->m(LD2/a;)V

    :goto_13
    move-object/from16 v0, v45

    goto :goto_14

    :cond_29
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    goto :goto_13

    :goto_14
    invoke-static {v0, v14, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v0, v46

    invoke-static {v0, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v14, LJ/p;->O:Z

    if-nez v0, :cond_2a

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2b

    :cond_2a
    invoke-static {v3, v14, v3, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2b
    invoke-static {v15, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {p0 .. p0}, LG2/a;->u(LV1/j4;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v0

    if-eqz v0, :cond_2e

    invoke-virtual {v0}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2e

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2c

    move-object/from16 v32, v0

    :cond_2c
    if-nez v32, :cond_2d

    goto :goto_16

    :cond_2d
    move-object/from16 v12, v32

    :goto_15
    move-object/from16 v2, v38

    goto :goto_17

    :cond_2e
    :goto_16
    const-string v0, "Your profile"

    move-object v12, v0

    goto :goto_15

    :goto_17
    iget-object v15, v2, LW1/b;->k:LD0/J;

    sget-object v20, LI0/y;->j:LI0/y;

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const v29, 0xfffffb

    invoke-static/range {v15 .. v29}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v31, 0x0

    const/16 v34, 0x0

    const/4 v13, 0x0

    move-object/from16 v1, v42

    iget-wide v3, v1, LW1/a;->b:J

    move-object v0, v14

    const/4 v5, 0x1

    move-wide v14, v3

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/16 v29, 0x1

    const/16 v30, 0x0

    const/16 v35, 0xc30

    const v36, 0xd7fa

    move-object/from16 v33, p2

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static/range {p0 .. p0}, LG2/a;->u(LV1/j4;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v3

    if-eqz v3, :cond_30

    invoke-virtual {v3}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v3

    const-string v4, "@"

    invoke-static {v4, v3}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2f

    goto :goto_19

    :cond_2f
    :goto_18
    move-object v12, v3

    goto :goto_1a

    :cond_30
    :goto_19
    const-string v3, "Set up your profile"

    goto :goto_18

    :goto_1a
    const-wide/high16 v3, 0x4025000000000000L    # 10.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v16

    const/16 v25, 0x0

    const/16 v26, 0x0

    iget-object v13, v2, LW1/b;->k:LD0/J;

    const-wide/16 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const v27, 0xfffffd

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v31, 0x0

    const/16 v34, 0x0

    const/4 v13, 0x0

    iget-wide v14, v1, LW1/a;->d:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/16 v29, 0x1

    const/16 v30, 0x0

    const/16 v35, 0xc30

    const v36, 0xd7fa

    move-object/from16 v33, p2

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    :goto_1b
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_31

    new-instance v1, LV1/g;

    const/4 v4, 0x2

    move-object/from16 v2, p0

    move/from16 v3, p3

    invoke-direct {v1, v2, v11, v3, v4}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_31
    return-void
.end method

.method public static final m(Li0/f;Ljava/lang/String;Ljava/lang/String;Lc0/u;LD2/a;LJ/p;II)V
    .locals 45

    move-object/from16 v0, p2

    move-object/from16 v14, p5

    move/from16 v15, p6

    const v1, -0x63feacba

    invoke-virtual {v14, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v15, 0x6

    move-object/from16 v13, p0

    if-nez v1, :cond_1

    invoke-virtual {v14, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v15

    goto :goto_1

    :cond_1
    move v1, v15

    :goto_1
    and-int/lit8 v2, v15, 0x30

    move-object/from16 v12, p1

    if-nez v2, :cond_3

    invoke-virtual {v14, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v15, 0x180

    if-nez v2, :cond_5

    invoke-virtual {v14, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    and-int/lit8 v2, p7, 0x8

    if-eqz v2, :cond_7

    or-int/lit16 v1, v1, 0xc00

    :cond_6
    move-object/from16 v4, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v4, v15, 0xc00

    if-nez v4, :cond_6

    move-object/from16 v4, p3

    invoke-virtual {v14, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v5, 0x800

    goto :goto_4

    :cond_8
    const/16 v5, 0x400

    :goto_4
    or-int/2addr v1, v5

    :goto_5
    and-int/lit16 v5, v15, 0x6000

    if-nez v5, :cond_a

    move-object/from16 v5, p4

    invoke-virtual {v14, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    const/16 v6, 0x4000

    goto :goto_6

    :cond_9
    const/16 v6, 0x2000

    :goto_6
    or-int/2addr v1, v6

    goto :goto_7

    :cond_a
    move-object/from16 v5, p4

    :goto_7
    and-int/lit16 v6, v1, 0x2493

    const/16 v7, 0x2492

    if-ne v6, v7, :cond_c

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v6

    if-nez v6, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object v1, v14

    goto/16 :goto_c

    :cond_c
    :goto_8
    if-eqz v2, :cond_d

    const/4 v2, 0x0

    move-object v4, v2

    :cond_d
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v14, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v6, LW1/c;->d:LJ/Y0;

    invoke-virtual {v14, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    move-object v11, v6

    check-cast v11, LW1/b;

    sget-object v10, LV/n;->a:LV/n;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v10, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v6

    const/16 v7, 0xc

    int-to-float v8, v7

    invoke-static {v8}, Lx/e;->a(F)Lx/d;

    move-result-object v7

    invoke-static {v6, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v7, 0x0

    const/16 v18, 0x7

    move v3, v8

    move-object/from16 v8, v16

    move/from16 v16, v9

    move-object/from16 v9, v17

    move-object/from16 v26, v10

    move-object/from16 v10, p4

    move-object v15, v11

    move/from16 v11, v18

    invoke-static/range {v6 .. v11}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v6

    const/16 v7, 0x8

    int-to-float v7, v7

    invoke-static {v6, v3, v7}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    sget-object v6, LV/b;->n:LV/h;

    sget-object v7, Lt/i;->a:Lt/g0;

    const/16 v8, 0x30

    invoke-static {v7, v6, v14, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v14, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v14, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v10, v14, LJ/p;->O:Z

    if-eqz v10, :cond_e

    invoke-virtual {v14, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_e
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_9
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v14, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v14, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v14, LJ/p;->O:Z

    if-nez v8, :cond_f

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_10

    :cond_f
    invoke-static {v7, v14, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v4, :cond_11

    iget-wide v6, v4, Lc0/u;->a:J

    :goto_a
    const/16 v3, 0x10

    goto :goto_b

    :cond_11
    iget-wide v6, v2, LW1/a;->d:J

    goto :goto_a

    :goto_b
    int-to-float v3, v3

    move-object/from16 v8, v26

    invoke-static {v8, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    and-int/lit8 v9, v1, 0xe

    or-int/lit16 v9, v9, 0x1b0

    const/4 v10, 0x0

    move/from16 v26, v1

    move-object/from16 v1, p0

    move-object v11, v2

    move-object v2, v10

    move-object/from16 v27, v4

    move-wide v4, v6

    move-object/from16 v6, p5

    move v7, v9

    invoke-static/range {v1 .. v7}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/16 v1, 0xb

    int-to-float v1, v1

    invoke-static {v8, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v14, v1}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v1, v15, LW1/b;->k:LD0/J;

    sget-object v33, LI0/y;->i:LI0/y;

    const/16 v40, 0x0

    const/16 v41, 0x0

    const-wide/16 v29, 0x0

    const-wide/16 v31, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const v42, 0xfffffb

    move-object/from16 v28, v1

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v21

    iget-wide v3, v11, LW1/a;->c:J

    invoke-static/range {v16 .. v16}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    shr-int/lit8 v1, v26, 0x3

    and-int/lit8 v23, v1, 0xe

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v16, 0x0

    move-object v1, v11

    move-wide/from16 v10, v16

    const/16 v16, 0x0

    move-object/from16 v12, v16

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-object/from16 v43, v15

    move-wide/from16 v14, v16

    const/16 v16, 0x2

    const/16 v17, 0x0

    const/16 v18, 0x1

    const/16 v24, 0xc30

    const v25, 0xd7f8

    move-object/from16 v44, v1

    move-object/from16 v1, p1

    move-object/from16 v22, p5

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v1, 0x41c3a938

    move-object/from16 v15, p5

    invoke-virtual {v15, v1}, LJ/p;->V(I)V

    if-eqz v0, :cond_12

    const-wide/high16 v1, 0x4023000000000000L    # 9.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v31

    const-wide v1, 0x3fd3333333333333L    # 0.3

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v36

    const/16 v40, 0x0

    const/16 v41, 0x0

    move-object/from16 v6, v43

    iget-object v1, v6, LW1/b;->e:LD0/J;

    const-wide/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v38, 0x0

    const v42, 0xffff7d

    move-object/from16 v28, v1

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    shr-int/lit8 v1, v26, 0x6

    and-int/lit8 v22, v1, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    move-object/from16 v2, v44

    iget-wide v2, v2, LW1/a;->d:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfffa

    move-object/from16 v0, p2

    move-object/from16 v21, p5

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_12
    const/4 v0, 0x0

    move-object/from16 v1, p5

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    move-object/from16 v4, v27

    :goto_c
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_13

    new-instance v9, LV1/x;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p6

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/x;-><init>(Li0/f;Ljava/lang/String;Ljava/lang/String;Lc0/u;LD2/a;II)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final n(Li0/f;Ljava/lang/String;ZLjava/lang/String;LD2/a;LJ/p;I)V
    .locals 55

    move/from16 v3, p2

    move-object/from16 v2, p3

    move-object/from16 v0, p5

    move/from16 v1, p6

    const v4, 0x524848c2

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v1, 0x6

    const/4 v5, 0x2

    move-object/from16 v15, p0

    if-nez v4, :cond_1

    invoke-virtual {v0, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    move v4, v5

    :goto_0
    or-int/2addr v4, v1

    goto :goto_1

    :cond_1
    move v4, v1

    :goto_1
    and-int/lit8 v6, v1, 0x30

    move-object/from16 v13, p1

    if-nez v6, :cond_3

    invoke-virtual {v0, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v4, v6

    :cond_3
    and-int/lit16 v6, v1, 0x180

    if-nez v6, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->h(Z)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_3

    :cond_4
    const/16 v6, 0x80

    :goto_3
    or-int/2addr v4, v6

    :cond_5
    and-int/lit16 v6, v1, 0xc00

    if-nez v6, :cond_7

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x800

    goto :goto_4

    :cond_6
    const/16 v6, 0x400

    :goto_4
    or-int/2addr v4, v6

    :cond_7
    and-int/lit16 v6, v1, 0x6000

    move-object/from16 v14, p4

    if-nez v6, :cond_9

    invoke-virtual {v0, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    const/16 v6, 0x4000

    goto :goto_5

    :cond_8
    const/16 v6, 0x2000

    :goto_5
    or-int/2addr v4, v6

    :cond_9
    move v6, v4

    and-int/lit16 v4, v6, 0x2493

    const/16 v7, 0x2492

    if-ne v4, v7, :cond_b

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    goto/16 :goto_11

    :cond_b
    :goto_6
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/a;

    sget-object v7, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    move-object v12, v7

    check-cast v12, LW1/b;

    sget-object v11, LV/n;->a:LV/n;

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v11, v10}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v7

    int-to-float v5, v5

    const/4 v8, 0x0

    const/4 v9, 0x1

    invoke-static {v7, v8, v5, v9}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v7

    const/16 v8, 0xe

    int-to-float v9, v8

    invoke-static {v9}, Lx/e;->a(F)Lx/d;

    move-result-object v9

    invoke-static {v7, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    if-eqz v3, :cond_d

    iget-wide v8, v4, LW1/a;->j:J

    iget-boolean v10, v4, LW1/a;->a:Z

    if-eqz v10, :cond_c

    const v10, 0x3f0ccccd    # 0.55f

    goto :goto_7

    :cond_c
    const v10, 0x3f59999a    # 0.85f

    :goto_7
    invoke-static {v10, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v8

    goto :goto_8

    :cond_d
    sget-wide v8, Lc0/u;->g:J

    :goto_8
    sget-object v10, Lc0/p;->a:LI0/E;

    invoke-static {v7, v8, v9, v10}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v7

    const/4 v9, 0x0

    const/16 v19, 0x0

    const/4 v8, 0x0

    const/16 v20, 0x7

    const/16 v29, 0xe

    move-object/from16 v30, v10

    const/high16 v16, 0x3f800000    # 1.0f

    move-object/from16 v10, v19

    move-object v15, v11

    move-object/from16 v11, p4

    move-object v13, v12

    move/from16 v12, v20

    invoke-static/range {v7 .. v12}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v7

    const/16 v8, 0xc

    int-to-float v8, v8

    const/16 v9, 0xa

    int-to-float v9, v9

    invoke-static {v7, v8, v9}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v7

    sget-object v8, LV/b;->n:LV/h;

    sget-object v9, Lt/i;->a:Lt/g0;

    const/16 v10, 0x30

    invoke-static {v9, v8, v0, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    iget v9, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v11, Lu0/k;->c:Lu0/j;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v11, v0, LJ/p;->O:Z

    if-eqz v11, :cond_e

    invoke-virtual {v0, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_e
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_9
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v1, v0, LJ/p;->O:Z

    if-nez v1, :cond_f

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    move/from16 v17, v5

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_a

    :cond_f
    move/from16 v17, v5

    :goto_a
    invoke-static {v9, v0, v9, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v3, :cond_11

    move-object v9, v8

    iget-wide v7, v4, LW1/a;->h:J

    goto :goto_b

    :cond_11
    move-object v9, v8

    iget-wide v7, v4, LW1/a;->c:J

    :goto_b
    const/16 v5, 0x13

    int-to-float v5, v5

    invoke-static {v15, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v18

    and-int/lit8 v5, v6, 0xe

    or-int/lit16 v5, v5, 0x1b0

    const/16 v19, 0x0

    move-object v14, v4

    move-object/from16 v4, p0

    move/from16 v31, v17

    move/from16 v17, v5

    move-object/from16 v5, v19

    move/from16 v32, v6

    move-object/from16 v6, v18

    move-object/from16 v33, v9

    move-object/from16 v9, p5

    move-object/from16 v34, v10

    move/from16 v10, v17

    invoke-static/range {v4 .. v10}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/16 v4, 0xb

    int-to-float v4, v4

    invoke-static {v15, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v0, v4}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v4, v13, LW1/b;->j:LD0/J;

    sget-object v40, LI0/y;->i:LI0/y;

    const/16 v47, 0x0

    const/16 v48, 0x0

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const-wide/16 v43, 0x0

    const-wide/16 v45, 0x0

    const v49, 0xfffffb

    move-object/from16 v35, v4

    invoke-static/range {v35 .. v49}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    if-eqz v3, :cond_12

    iget-wide v4, v14, LW1/a;->b:J

    :goto_c
    move-wide v6, v4

    goto :goto_d

    :cond_12
    iget-wide v4, v14, LW1/a;->c:J

    goto :goto_c

    :goto_d
    invoke-static/range {v16 .. v16}, Lt/f0;->c(F)LV/q;

    move-result-object v5

    shr-int/lit8 v4, v32, 0x3

    and-int/lit8 v26, v4, 0xe

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x0

    move-object/from16 v50, v11

    move-object v11, v4

    move-object/from16 v51, v12

    move-object v12, v4

    const-wide/16 v16, 0x0

    move-object/from16 v52, v13

    move-object v4, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v53, v15

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v27, 0xc30

    const v28, 0xd7f8

    move-object/from16 v54, v4

    move-object/from16 v4, p1

    move-object/from16 v25, p5

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v4, -0x4cd706a2

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    const/4 v4, 0x0

    if-eqz v2, :cond_16

    sget-object v5, Lx/e;->a:Lx/d;

    move-object/from16 v6, v53

    invoke-static {v6, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    move-object/from16 v6, v54

    iget-wide v7, v6, LW1/a;->j:J

    move-object/from16 v9, v30

    invoke-static {v5, v7, v8, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/4 v7, 0x7

    int-to-float v7, v7

    move/from16 v8, v31

    invoke-static {v5, v7, v8}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v5

    sget-object v7, LV/b;->h:LV/i;

    invoke-static {v7, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v7

    iget v8, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v0, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v10, v0, LJ/p;->O:Z

    if-eqz v10, :cond_13

    move-object/from16 v10, v51

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    :goto_e
    move-object/from16 v10, v50

    goto :goto_f

    :cond_13
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    goto :goto_e

    :goto_f
    invoke-static {v10, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v7, v33

    invoke-static {v7, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-nez v7, :cond_14

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v7, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_15

    :cond_14
    move-object/from16 v7, v34

    invoke-static {v8, v0, v8, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    invoke-static {v1, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v1, 0x9

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v10

    const-wide v7, 0x3fd3333333333333L    # 0.3

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v15

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v7, v52

    iget-object v7, v7, LW1/b;->e:LD0/J;

    const-wide/16 v8, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v17, 0x0

    const v21, 0xffff7d

    invoke-static/range {v7 .. v21}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    shr-int/lit8 v1, v32, 0x9

    and-int/lit8 v26, v1, 0xe

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/4 v5, 0x0

    iget-wide v6, v6, LW1/a;->h:J

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v27, 0x0

    const v28, 0xfffa

    move v1, v4

    move-object/from16 v4, p3

    move-object/from16 v25, p5

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v4, 0x1

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    goto :goto_10

    :cond_16
    move v1, v4

    const/4 v4, 0x1

    :goto_10
    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    :goto_11
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_17

    new-instance v8, LV1/v;

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LV1/v;-><init>(Li0/f;Ljava/lang/String;ZLjava/lang/String;LD2/a;I)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_17
    return-void
.end method

.method public static final o(Ljava/lang/String;IJZLD2/a;LJ/p;I)V
    .locals 34

    move-wide/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v0, p6

    move/from16 v2, p7

    const v1, -0x22905714

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v2, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x4

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v2

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v6, v2

    :goto_1
    and-int/lit8 v7, v2, 0x30

    move/from16 v8, p1

    if-nez v7, :cond_3

    invoke-virtual {v0, v8}, LJ/p;->e(I)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x20

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v6, v7

    :cond_3
    and-int/lit16 v7, v2, 0x180

    if-nez v7, :cond_5

    invoke-virtual {v0, v3, v4}, LJ/p;->f(J)Z

    move-result v7

    if-eqz v7, :cond_4

    const/16 v7, 0x100

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v6, v7

    :cond_5
    and-int/lit16 v7, v2, 0xc00

    if-nez v7, :cond_7

    invoke-virtual {v0, v5}, LJ/p;->h(Z)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x800

    goto :goto_4

    :cond_6
    const/16 v7, 0x400

    :goto_4
    or-int/2addr v6, v7

    :cond_7
    and-int/lit16 v7, v2, 0x6000

    move-object/from16 v15, p5

    if-nez v7, :cond_9

    invoke-virtual {v0, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x4000

    goto :goto_5

    :cond_8
    const/16 v7, 0x2000

    :goto_5
    or-int/2addr v6, v7

    :cond_9
    and-int/lit16 v7, v6, 0x2493

    const/16 v9, 0x2492

    if-ne v7, v9, :cond_b

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_b
    :goto_6
    sget-object v7, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LW1/a;

    sget-object v9, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v9}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    check-cast v14, LW1/b;

    sget-object v13, LV/n;->a:LV/n;

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v13, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v9

    const/16 v10, 0xc

    int-to-float v11, v10

    invoke-static {v11}, Lx/e;->a(F)Lx/d;

    move-result-object v10

    invoke-static {v9, v10}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v9

    if-eqz v5, :cond_d

    move-object/from16 v16, v13

    iget-wide v12, v7, LW1/a;->j:J

    iget-boolean v10, v7, LW1/a;->a:Z

    if-eqz v10, :cond_c

    const v10, 0x3ee66666    # 0.45f

    goto :goto_7

    :cond_c
    const v10, 0x3f333333    # 0.7f

    :goto_7
    invoke-static {v10, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v12

    goto :goto_8

    :cond_d
    move-object/from16 v16, v13

    sget-wide v12, Lc0/u;->g:J

    :goto_8
    sget-object v10, Lc0/p;->a:LI0/E;

    invoke-static {v9, v12, v13, v10}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v9

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x7

    move-object/from16 v31, v10

    move/from16 v10, v18

    move/from16 v32, v11

    move-object v11, v12

    const/high16 v17, 0x3f800000    # 1.0f

    move-object v12, v13

    move-object/from16 v33, v16

    move-object/from16 v13, p5

    move-object v15, v14

    move/from16 v14, v19

    invoke-static/range {v9 .. v14}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v9

    const/16 v10, 0x8

    int-to-float v10, v10

    move/from16 v11, v32

    invoke-static {v9, v11, v10}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v9

    sget-object v10, LV/b;->n:LV/h;

    sget-object v12, Lt/i;->a:Lt/g0;

    const/16 v13, 0x30

    invoke-static {v12, v10, v0, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v10

    iget v12, v0, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v0, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v14, Lu0/k;->c:Lu0/j;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-eqz v1, :cond_e

    invoke-virtual {v0, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_e
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_9
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v0, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v13, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v0, LJ/p;->O:Z

    if-nez v2, :cond_f

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v2, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    :cond_f
    invoke-static {v12, v0, v12, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v8, v33

    invoke-static {v8, v11}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v9

    sget-object v12, Lx/e;->a:Lx/d;

    invoke-static {v9, v12}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v9

    move/from16 v16, v6

    const v6, 0x3e3851ec    # 0.18f

    move-object/from16 v18, v7

    invoke-static {v6, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v6

    move-object/from16 v5, v31

    invoke-static {v9, v6, v7, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v6

    sget-object v7, LV/b;->h:LV/i;

    const/4 v9, 0x0

    invoke-static {v7, v9}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v7

    iget v9, v0, LJ/p;->P:I

    move-object/from16 v20, v15

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v0, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    move/from16 v32, v11

    iget-boolean v11, v0, LJ/p;->O:Z

    if-eqz v11, :cond_11

    invoke-virtual {v0, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_11
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_a
    invoke-static {v1, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v0, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-nez v1, :cond_12

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    :cond_12
    invoke-static {v9, v0, v9, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_13
    invoke-static {v2, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v1, 0x7

    int-to-float v1, v1

    invoke-static {v8, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v1, v12}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    invoke-static {v1, v3, v4, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lt/n;->a(LV/q;LJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move/from16 v2, v32

    invoke-static {v8, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v0, v2}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v9, v20

    iget-object v2, v9, LW1/b;->k:LD0/J;

    sget-object v24, LI0/y;->i:LI0/y;

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v20, 0x0

    const-wide/16 v22, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v29, 0x0

    const v33, 0xfffffb

    move-object/from16 v19, v2

    invoke-static/range {v19 .. v33}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v26

    if-eqz p4, :cond_14

    move-object/from16 v7, v18

    iget-wide v5, v7, LW1/a;->b:J

    :goto_b
    move-wide/from16 v31, v5

    goto :goto_c

    :cond_14
    move-object/from16 v7, v18

    iget-wide v5, v7, LW1/a;->c:J

    goto :goto_b

    :goto_c
    invoke-static/range {v17 .. v17}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    move-object v5, v7

    move-object v7, v2

    and-int/lit8 v28, v16, 0xe

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    move-object v2, v9

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x2

    const/16 v22, 0x0

    const/16 v23, 0x1

    const/16 v29, 0xc30

    const v30, 0xd7f8

    move-object/from16 v6, p0

    move-wide/from16 v8, v31

    move-object/from16 v27, p6

    invoke-static/range {v6 .. v30}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    const-wide/high16 v7, 0x4023000000000000L    # 9.5

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v12

    const-wide v7, 0x3fd3333333333333L    # 0.3

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v17

    const/16 v21, 0x0

    const/16 v22, 0x0

    iget-object v9, v2, LW1/b;->e:LD0/J;

    const-wide/16 v10, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    const v23, 0xffff7d

    invoke-static/range {v9 .. v23}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v26

    iget-wide v8, v5, LW1/a;->d:J

    const/16 v25, 0x0

    const/16 v28, 0x0

    const/4 v7, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v29, 0x0

    const v30, 0xfffa

    move-object/from16 v27, p6

    invoke-static/range {v6 .. v30}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_15

    new-instance v9, LV1/t;

    move-object v0, v9

    move-object/from16 v1, p0

    move/from16 v2, p1

    move-wide/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/t;-><init>(Ljava/lang/String;IJZLD2/a;I)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_15
    return-void
.end method

.method public static final p(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, p2

    move/from16 v11, p3

    const-string v2, "state"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "vm"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, -0x7866b0d0

    invoke-virtual {v10, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v11, 0x6

    if-nez v2, :cond_2

    and-int/lit8 v2, v11, 0x8

    if-nez v2, :cond_0

    invoke-virtual {v10, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_0

    :cond_0
    invoke-virtual {v10, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_0
    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_1

    :cond_1
    const/4 v2, 0x2

    :goto_1
    or-int/2addr v2, v11

    goto :goto_2

    :cond_2
    move v2, v11

    :goto_2
    and-int/lit8 v4, v11, 0x30

    const/16 v5, 0x10

    if-nez v4, :cond_5

    and-int/lit8 v4, v11, 0x40

    if-nez v4, :cond_3

    invoke-virtual {v10, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_3

    :cond_3
    invoke-virtual {v10, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    :goto_3
    if-eqz v4, :cond_4

    const/16 v4, 0x20

    goto :goto_4

    :cond_4
    move v4, v5

    :goto_4
    or-int/2addr v2, v4

    :cond_5
    and-int/lit8 v2, v2, 0x13

    const/16 v4, 0x12

    if-ne v2, v4, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto/16 :goto_b

    :cond_7
    :goto_5
    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v10, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/b;

    const v4, 0x25c2ae7

    invoke-virtual {v10, v4}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v6, LJ/l;->a:LJ/W;

    const/4 v7, 0x0

    if-ne v4, v6, :cond_8

    sget-object v4, LJ/W;->i:LJ/W;

    invoke-static {v7, v4}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v4

    invoke-virtual {v10, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v4, LJ/c0;

    const/4 v8, 0x0

    invoke-virtual {v10, v8}, LJ/p;->q(Z)V

    iget-object v9, v0, LV1/j4;->B:LV1/h4;

    if-eqz v9, :cond_9

    invoke-interface {v4, v9}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_9
    if-nez v9, :cond_a

    invoke-interface {v4}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/h4;

    goto :goto_6

    :cond_a
    move-object v4, v9

    :goto_6
    new-instance v12, Lt/M;

    const/4 v13, 0x3

    const/4 v14, 0x4

    invoke-direct {v12, v13, v14}, Lt/M;-><init>(II)V

    sget-object v13, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v13, v12}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v14

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v12

    if-eqz v12, :cond_b

    const/16 v12, 0xa4

    :goto_7
    int-to-float v12, v12

    move/from16 v18, v12

    goto :goto_8

    :cond_b
    const/16 v12, 0x1c

    goto :goto_7

    :goto_8
    int-to-float v5, v5

    const/16 v19, 0x2

    const/16 v16, 0x0

    move v15, v5

    move/from16 v17, v5

    invoke-static/range {v14 .. v19}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v5

    sget-object v12, LV/b;->k:LV/i;

    invoke-static {v12, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v12

    iget v13, v10, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v10, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v15, Lu0/k;->c:Lu0/j;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v3, v10, LJ/p;->O:Z

    if-eqz v3, :cond_c

    invoke-virtual {v10, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_c
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_9
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, v10, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v10, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v10, LJ/p;->O:Z

    if-nez v12, :cond_d

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v12, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_e

    :cond_d
    invoke-static {v13, v10, v13, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_e
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v10, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v9, :cond_f

    const/4 v3, 0x1

    goto :goto_a

    :cond_f
    move v3, v8

    :goto_a
    const/16 v5, 0xb4

    const/4 v9, 0x6

    invoke-static {v5, v8, v7, v9}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v13

    const/4 v14, 0x2

    invoke-static {v13, v14}, Ln/q;->a(Lo/m0;I)Ln/v;

    move-result-object v13

    const/16 v14, 0xdc

    invoke-static {v14, v8, v7, v9}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v14

    const v15, 0x26cf2d04

    invoke-virtual {v10, v15}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v6, :cond_10

    new-instance v15, LG1/c;

    const/16 v12, 0xf

    invoke-direct {v15, v12}, LG1/c;-><init>(I)V

    invoke-virtual {v10, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    check-cast v15, LD2/c;

    invoke-virtual {v10, v8}, LJ/p;->q(Z)V

    new-instance v12, LT/b;

    const/4 v5, 0x1

    invoke-direct {v12, v5, v15}, LT/b;-><init>(ILD2/c;)V

    new-instance v5, Ln/v;

    new-instance v15, Ln/E;

    new-instance v7, Ln/C;

    invoke-direct {v7, v12, v14}, Ln/C;-><init>(LD2/c;Lo/m0;)V

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x3d

    move-object/from16 v19, v15

    move-object/from16 v21, v7

    invoke-direct/range {v19 .. v25}, Ln/E;-><init>(Ln/x;Ln/C;Ld1/d;ZLjava/util/LinkedHashMap;I)V

    invoke-direct {v5, v15}, Ln/v;-><init>(Ln/E;)V

    invoke-virtual {v13, v5}, Ln/v;->a(Ln/v;)Ln/v;

    move-result-object v5

    const/4 v7, 0x0

    const/16 v12, 0xb4

    invoke-static {v12, v8, v7, v9}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v12

    const/4 v7, 0x2

    and-int/lit8 v7, v7, 0x1

    const/4 v13, 0x0

    if-eqz v7, :cond_11

    const/4 v7, 0x5

    const/4 v12, 0x0

    const/high16 v14, 0x43c80000    # 400.0f

    invoke-static {v13, v14, v12, v7}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v12

    :cond_11
    new-instance v7, Ln/w;

    new-instance v14, Ln/E;

    new-instance v15, Ln/x;

    invoke-direct {v15, v13, v12}, Ln/x;-><init>(FLo/z;)V

    const/16 v21, 0x0

    const/16 v24, 0x3e

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v18, v14

    move-object/from16 v19, v15

    invoke-direct/range {v18 .. v24}, Ln/E;-><init>(Ln/x;Ln/C;Ld1/d;ZLjava/util/LinkedHashMap;I)V

    invoke-direct {v7, v14}, Ln/w;-><init>(Ln/E;)V

    const/16 v12, 0xc8

    const/4 v13, 0x0

    invoke-static {v12, v8, v13, v9}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v9

    const v12, 0x26cf3784

    invoke-virtual {v10, v12}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v6, :cond_12

    new-instance v12, LG1/c;

    const/16 v6, 0x10

    invoke-direct {v12, v6}, LG1/c;-><init>(I)V

    invoke-virtual {v10, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast v12, LD2/c;

    invoke-virtual {v10, v8}, LJ/p;->q(Z)V

    new-instance v6, LT/b;

    const/4 v8, 0x2

    invoke-direct {v6, v8, v12}, LT/b;-><init>(ILD2/c;)V

    new-instance v8, Ln/w;

    new-instance v12, Ln/E;

    new-instance v13, Ln/C;

    invoke-direct {v13, v6, v9}, Ln/C;-><init>(LD2/c;Lo/m0;)V

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x3d

    move-object/from16 v18, v12

    move-object/from16 v20, v13

    invoke-direct/range {v18 .. v24}, Ln/E;-><init>(Ln/x;Ln/C;Ld1/d;ZLjava/util/LinkedHashMap;I)V

    invoke-direct {v8, v12}, Ln/w;-><init>(Ln/E;)V

    invoke-virtual {v7, v8}, Ln/w;->a(Ln/w;)Ln/w;

    move-result-object v6

    new-instance v7, LV1/d1;

    invoke-direct {v7, v4, v1, v2}, LV1/d1;-><init>(LV1/h4;LV1/S2;LW1/b;)V

    const v2, -0x615f52f2

    invoke-static {v2, v7, v10}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v4, 0x0

    const/4 v8, 0x0

    const v9, 0x30d80

    move v2, v3

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    move-object v6, v8

    move-object/from16 v8, p2

    invoke-static/range {v2 .. v9}, Landroidx/compose/animation/a;->b(ZLV/q;Ln/v;Ln/w;Ljava/lang/String;LR/a;LJ/p;I)V

    const/4 v2, 0x1

    invoke-virtual {v10, v2}, LJ/p;->q(Z)V

    :goto_b
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_13

    new-instance v3, LV1/g;

    const/16 v4, 0xd

    invoke-direct {v3, v0, v1, v11, v4}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v3, v2, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final q(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 22

    move-object/from16 v9, p0

    move-object/from16 v10, p1

    move-object/from16 v11, p2

    move/from16 v12, p3

    const-string v0, "state"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x4cd0197d

    invoke-virtual {v11, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v12, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v12, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v11, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v11, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v12

    goto :goto_2

    :cond_2
    move v0, v12

    :goto_2
    and-int/lit8 v1, v12, 0x30

    const/16 v2, 0x20

    if-nez v1, :cond_5

    and-int/lit8 v1, v12, 0x40

    if-nez v1, :cond_3

    invoke-virtual {v11, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_3

    :cond_3
    invoke-virtual {v11, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_3
    if-eqz v1, :cond_4

    move v1, v2

    goto :goto_4

    :cond_4
    const/16 v1, 0x10

    :goto_4
    or-int/2addr v0, v1

    :cond_5
    and-int/lit8 v1, v0, 0x13

    const/16 v3, 0x12

    if-ne v1, v3, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_7
    :goto_5
    iget-object v8, v9, LV1/j4;->x:LV1/i4;

    if-nez v8, :cond_9

    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v1, LV1/g;

    const/16 v2, 0xf

    invoke-direct {v1, v9, v10, v12, v2}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_8
    return-void

    :cond_9
    iget-object v1, v9, LV1/j4;->e:Ljava/util/Map;

    iget-object v3, v8, LV1/i4;->a:Ljava/lang/String;

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Lcom/ar/music/app/data/Track;

    if-nez v4, :cond_b

    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_a

    new-instance v1, LV1/g;

    const/16 v2, 0x10

    invoke-direct {v1, v9, v10, v12, v2}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_a
    return-void

    :cond_b
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v11, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v11, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, LW1/b;

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v1

    const v7, 0x45190a4b

    invoke-virtual {v11, v7}, LJ/p;->V(I)V

    invoke-virtual {v11, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v13, LJ/l;->a:LJ/W;

    if-nez v3, :cond_c

    if-ne v7, v13, :cond_d

    :cond_c
    sget-object v3, LJ/W;->i:LJ/W;

    const-string v7, "root"

    invoke-static {v7, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v7

    invoke-virtual {v11, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v7, LJ/c0;

    const/4 v3, 0x0

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    const v14, 0x45191271

    invoke-virtual {v11, v14}, LJ/p;->V(I)V

    and-int/lit8 v14, v0, 0x70

    const/4 v15, 0x1

    if-eq v14, v2, :cond_f

    and-int/lit8 v0, v0, 0x40

    if-eqz v0, :cond_e

    invoke-virtual {v11, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    goto :goto_6

    :cond_e
    move v0, v3

    goto :goto_7

    :cond_f
    :goto_6
    move v0, v15

    :goto_7
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_10

    if-ne v2, v13, :cond_11

    :cond_10
    new-instance v2, LV1/c1;

    const/16 v0, 0x13

    invoke-direct {v2, v10, v0}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v11, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object v14, v2

    check-cast v14, LD2/a;

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    const v0, 0x451917bd

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    invoke-virtual {v11, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v11, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_12

    if-ne v2, v13, :cond_13

    :cond_12
    new-instance v2, LV1/Y0;

    const/4 v0, 0x3

    invoke-direct {v2, v14, v7, v0}, LV1/Y0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v11, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    check-cast v2, LD2/a;

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    invoke-static {v3, v2, v11, v3, v15}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    sget-object v0, LV/n;->a:LV/n;

    move-object v2, v4

    iget-wide v3, v5, LW1/a;->u:J

    sget-object v15, Lc0/p;->a:LI0/E;

    sget-object v9, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v9, v3, v4, v15}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v16

    const v3, 0x45193061

    invoke-virtual {v11, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v13, :cond_14

    new-instance v3, Ls/i;

    invoke-direct {v3}, Ls/i;-><init>()V

    invoke-virtual {v11, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object/from16 v17, v3

    check-cast v17, Ls/i;

    const/4 v3, 0x0

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    const v3, 0x451937c5

    invoke-virtual {v11, v3}, LJ/p;->V(I)V

    invoke-virtual {v11, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_15

    if-ne v4, v13, :cond_16

    :cond_15
    new-instance v4, LV1/a;

    const/4 v3, 0x2

    invoke-direct {v4, v14, v3}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v11, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object/from16 v20, v4

    check-cast v20, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x1c

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v3

    if-eqz v1, :cond_17

    sget-object v4, LV/b;->k:LV/i;

    :goto_8
    const/4 v9, 0x0

    goto :goto_9

    :cond_17
    sget-object v4, LV/b;->h:LV/i;

    goto :goto_8

    :goto_9
    invoke-static {v4, v9}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v9, v11, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v11, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v12, v11, LJ/p;->O:Z

    if-eqz v12, :cond_18

    invoke-virtual {v11, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_18
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_a
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v11, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v11, LJ/p;->O:Z

    if-nez v10, :cond_19

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1a

    :cond_19
    invoke-static {v9, v11, v9, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1a
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v11, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v3, 0x1a4

    int-to-float v3, v3

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v0

    const/16 v3, 0x18

    if-eqz v1, :cond_1b

    const/16 v4, 0xa

    int-to-float v4, v4

    goto :goto_b

    :cond_1b
    int-to-float v4, v3

    :goto_b
    if-eqz v1, :cond_1c

    const/16 v1, 0xe

    int-to-float v1, v1

    goto :goto_c

    :cond_1c
    int-to-float v1, v3

    :goto_c
    invoke-static {v0, v4, v1}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    invoke-static {v0}, Lt/b;->h(LV/q;)LV/q;

    move-result-object v16

    const v0, -0x4ad52b00

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_1d

    new-instance v0, Ls/i;

    invoke-direct {v0}, Ls/i;-><init>()V

    invoke-virtual {v11, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    move-object/from16 v17, v0

    check-cast v17, Ls/i;

    const v0, -0x4ad523a4

    const/4 v1, 0x0

    invoke-static {v11, v1, v0}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_1e

    new-instance v0, LF1/e;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LF1/e;-><init>(I)V

    invoke-virtual {v11, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    move-object/from16 v20, v0

    check-cast v20, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x1c

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v9

    const/16 v0, 0x1c

    int-to-float v10, v0

    const/4 v0, 0x0

    int-to-float v0, v0

    new-instance v12, Lt/Z;

    invoke-direct {v12, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    int-to-float v13, v3

    new-instance v15, LV1/W2;

    move-object v0, v15

    move-object/from16 v1, p0

    move-object v3, v14

    move-object v4, v6

    move-object v6, v7

    move-object/from16 v7, p1

    invoke-direct/range {v0 .. v8}, LV1/W2;-><init>(LV1/j4;Lcom/ar/music/app/data/Track;LD2/a;LW1/b;LW1/a;LJ/c0;LV1/S2;LV1/i4;)V

    const v0, 0x6586adcc

    invoke-static {v0, v15, v11}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v8, 0x10

    const/4 v4, 0x0

    const v7, 0x30db0

    move-object v0, v9

    move v1, v10

    move-object v2, v12

    move v3, v13

    move-object/from16 v6, p2

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    :goto_d
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_1f

    new-instance v1, LV1/g;

    const/16 v2, 0xc

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v1, v3, v4, v5, v2}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_1f
    return-void
.end method

.method public static final r(LJ/c0;LV1/S2;)V
    .locals 64

    move-object/from16 v0, p1

    invoke-interface/range {p0 .. p0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-interface/range {p0 .. p0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "name"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x2a

    invoke-static {v2, v1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getPALETTES()Ljava/util/List;

    move-result-object v4

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getPALETTES()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    rem-int v6, v3, v6

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Palette;

    const-string v10, "fold"

    const-string v11, "tide"

    const-string v6, "ripple"

    const-string v7, "orbit"

    const-string v8, "veil"

    const-string v9, "bloom"

    const-string v12, "totem"

    const-string v13, "solar"

    filled-new-array/range {v6 .. v13}, [Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    new-instance v12, Lcom/ar/music/app/data/UserPlaylist;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    const/16 v9, 0x24

    invoke-static {v9}, Lp3/d;->q(I)V

    invoke-static {v7, v8, v9}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    move-result-object v7

    const-string v8, "toString(...)"

    invoke-static {v8, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "up-"

    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lr2/t;->d:Lr2/t;

    invoke-virtual {v4}, Lcom/ar/music/app/data/Palette;->getKey()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v4

    rem-int/2addr v3, v4

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v10, v3

    check-cast v10, Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    const-string v6, "Personal playlist"

    move-object v3, v12

    move-object v4, v7

    move-object v7, v8

    move-object v8, v9

    move-object v9, v10

    move-wide v10, v13

    invoke-direct/range {v3 .. v11}, Lcom/ar/music/app/data/UserPlaylist;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)V

    :cond_2
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v13, v3

    check-cast v13, LV1/j4;

    invoke-static {v12}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    iget-object v5, v13, LV1/j4;->f:Ljava/util/List;

    invoke-static {v4, v5}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v18

    const/16 v61, 0x0

    const/16 v62, -0x21

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const-wide/16 v45, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const v63, 0xffff

    invoke-static/range {v13 .. v63}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static/range {p1 .. p1}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v3, LV1/u2;

    invoke-direct {v3, v0, v12, v2}, LV1/u2;-><init>(LV1/S2;Lcom/ar/music/app/data/UserPlaylist;Lu2/d;)V

    const/4 v4, 0x3

    invoke-static {v1, v2, v2, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-virtual {v12}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Created \u201c"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\u201d"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "success"

    invoke-virtual {v0, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v12}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v2

    :goto_0
    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LV1/S2;->W(Z)V

    sget-object v1, LV1/T2;->g:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v1, LV1/C1;->e:LV1/C1;

    invoke-virtual {v0, v1}, LV1/S2;->V(LV1/C1;)V

    const-string v1, "userPlaylist"

    invoke-virtual {v0, v1, v2}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public static final s(Ljava/lang/String;)J
    .locals 17

    move-object/from16 v0, p0

    const/4 v1, 0x1

    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_18

    sget v3, LO2/a;->g:I

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x2b

    const/16 v6, 0x2d

    if-eq v4, v5, :cond_0

    if-eq v4, v6, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    move v4, v1

    :goto_0
    if-lez v4, :cond_1

    move v5, v1

    goto :goto_1

    :cond_1
    move v5, v3

    :goto_1
    if-eqz v5, :cond_2

    invoke-static {v0, v6}, LN2/o;->T0(Ljava/lang/String;C)Z

    move-result v5

    if-eqz v5, :cond_2

    move v5, v1

    goto :goto_2

    :cond_2
    move v5, v3

    :goto_2
    if-le v2, v4, :cond_17

    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const/16 v7, 0x50

    if-ne v6, v7, :cond_16

    add-int/2addr v4, v1

    if-eq v4, v2, :cond_15

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    move v9, v3

    :goto_3
    if-ge v4, v2, :cond_13

    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v10

    const/16 v11, 0x54

    if-ne v10, v11, :cond_4

    if-nez v9, :cond_3

    add-int/2addr v4, v1

    if-eq v4, v2, :cond_3

    move v9, v1

    goto :goto_3

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_4
    move v10, v4

    :goto_4
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    move-result v11

    if-ge v10, v11, :cond_6

    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    move-result v11

    const/16 v12, 0x30

    if-gt v12, v11, :cond_5

    const/16 v12, 0x3a

    if-ge v11, v12, :cond_5

    goto :goto_5

    :cond_5
    const-string v12, "+-."

    invoke-static {v12, v11}, LN2/o;->w0(Ljava/lang/CharSequence;C)Z

    move-result v11

    if-eqz v11, :cond_6

    :goto_5
    add-int/2addr v10, v1

    goto :goto_4

    :cond_6
    invoke-virtual {v0, v4, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v10

    const-string v11, "substring(...)"

    invoke-static {v11, v10}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v12

    if-eqz v12, :cond_12

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v12

    add-int/2addr v12, v4

    if-ltz v12, :cond_11

    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v12, v4, :cond_11

    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    move-result v4

    add-int/2addr v12, v1

    if-nez v9, :cond_8

    const/16 v13, 0x44

    if-ne v4, v13, :cond_7

    sget-object v4, LO2/c;->j:LO2/c;

    goto :goto_6

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid or unsupported duration ISO non-time unit: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    const/16 v13, 0x48

    if-eq v4, v13, :cond_b

    const/16 v13, 0x4d

    if-eq v4, v13, :cond_a

    const/16 v13, 0x53

    if-ne v4, v13, :cond_9

    sget-object v4, LO2/c;->g:LO2/c;

    goto :goto_6

    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid duration ISO time unit: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    sget-object v4, LO2/c;->h:LO2/c;

    goto :goto_6

    :cond_b
    sget-object v4, LO2/c;->i:LO2/c;

    :goto_6
    if-eqz v6, :cond_d

    invoke-virtual {v6, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v6

    if-lez v6, :cond_c

    goto :goto_7

    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unexpected order of duration components"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    :goto_7
    const/16 v6, 0x2e

    const/4 v13, 0x6

    invoke-static {v10, v6, v3, v3, v13}, LN2/o;->D0(Ljava/lang/CharSequence;CIZI)I

    move-result v6

    sget-object v13, LO2/c;->g:LO2/c;

    if-ne v4, v13, :cond_10

    if-lez v6, :cond_10

    invoke-virtual {v10, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v13

    invoke-static {v11, v13}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13}, Landroid/support/v4/media/session/b;->W(Ljava/lang/String;)J

    move-result-wide v13

    invoke-static {v13, v14, v4}, Landroid/support/v4/media/session/b;->Z(JLO2/c;)J

    move-result-wide v13

    invoke-static {v7, v8, v13, v14}, LO2/a;->e(JJ)J

    move-result-wide v7

    invoke-virtual {v10, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v6

    invoke-static {v11, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v10

    sget-object v6, LO2/c;->e:LO2/c;

    invoke-static {v10, v11, v4, v6}, Lm0/d;->x(DLO2/c;LO2/c;)D

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    move-result v6

    if-nez v6, :cond_f

    invoke-static {v13, v14}, LG2/a;->I(D)J

    move-result-wide v13

    const-wide v15, -0x3ffffffffffa14bfL    # -2.0000000001722644

    cmp-long v6, v15, v13

    if-gtz v6, :cond_e

    const-wide v15, 0x3ffffffffffa14c0L    # 1.999999999913868

    cmp-long v6, v13, v15

    if-gez v6, :cond_e

    shl-long v10, v13, v1

    sget v6, LO2/a;->g:I

    sget v6, LO2/b;->a:I

    goto :goto_8

    :cond_e
    sget-object v6, LO2/c;->f:LO2/c;

    invoke-static {v10, v11, v4, v6}, Lm0/d;->x(DLO2/c;LO2/c;)D

    move-result-wide v10

    invoke-static {v10, v11}, LG2/a;->I(D)J

    move-result-wide v10

    invoke-static {v10, v11}, Landroid/support/v4/media/session/b;->H(J)J

    move-result-wide v10

    :goto_8
    invoke-static {v7, v8, v10, v11}, LO2/a;->e(JJ)J

    move-result-wide v7

    :goto_9
    move-object v6, v4

    move v4, v12

    goto/16 :goto_3

    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Duration value cannot be NaN."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_10
    invoke-static {v10}, Landroid/support/v4/media/session/b;->W(Ljava/lang/String;)J

    move-result-wide v10

    invoke-static {v10, v11, v4}, Landroid/support/v4/media/session/b;->Z(JLO2/c;)J

    move-result-wide v10

    invoke-static {v7, v8, v10, v11}, LO2/a;->e(JJ)J

    move-result-wide v7

    goto :goto_9

    :cond_11
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Missing unit for value "

    invoke-virtual {v1, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_13
    if-eqz v5, :cond_14

    shr-long v2, v7, v1

    neg-long v2, v2

    long-to-int v0, v7

    and-int/2addr v0, v1

    shl-long v1, v2, v1

    int-to-long v3, v0

    add-long v7, v1, v3

    sget v0, LO2/b;->a:I

    :cond_14
    return-wide v7

    :cond_15
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_16
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "No components"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_18
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "The string is empty"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static t(Lcom/google/common/util/concurrent/A;Lcom/google/common/util/concurrent/t;Ljava/util/concurrent/Executor;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lcom/google/common/util/concurrent/u;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/google/common/util/concurrent/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {p0, v0, p2}, Lcom/google/common/util/concurrent/A;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static u(IILjava/lang/String;)Ljava/lang/String;
    .locals 0

    if-gez p0, :cond_0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {p2, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must not be negative"

    invoke-static {p1, p0}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    if-ltz p1, :cond_1

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p2, p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must not be greater than size (%s)"

    invoke-static {p1, p0}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p2, "negative size: "

    invoke-static {p1, p2}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static v(Ljava/lang/String;Z)V
    .locals 0

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static w(ZLjava/lang/String;J)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static x(II)V
    .locals 2

    if-ltz p0, :cond_1

    if-lt p0, p1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "index"

    if-ltz p0, :cond_3

    if-ltz p1, :cond_2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {v1, p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must be less than size (%s)"

    invoke-static {p1, p0}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "negative size: "

    invoke-static {p1, v0}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must not be negative"

    invoke-static {p1, p0}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    :goto_1
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static y(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static z(II)V
    .locals 2

    if-ltz p0, :cond_0

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "index"

    invoke-static {p0, p1, v1}, Landroid/support/v4/media/session/b;->u(IILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public abstract E(Landroid/content/Context;[La1/d;)Landroid/graphics/Typeface;
.end method

.method public K([La1/d;)La1/d;
    .locals 7

    array-length v0, p1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const v3, 0x7fffffff

    :goto_0
    if-ge v1, v0, :cond_2

    aget-object v4, p1, v1

    iget v5, v4, La1/d;->c:I

    add-int/lit16 v5, v5, -0x190

    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    move-result v5

    mul-int/lit8 v5, v5, 0x2

    iget-boolean v6, v4, La1/d;->d:Z

    add-int/2addr v6, v5

    if-eqz v2, :cond_0

    if-le v3, v6, :cond_1

    :cond_0
    move-object v2, v4

    move v3, v6

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-object v2
.end method
