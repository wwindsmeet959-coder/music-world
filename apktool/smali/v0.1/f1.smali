.class public abstract Lv0/f1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Lv0/f1;->a:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static final a(Landroid/content/Context;)LT2/O;
    .locals 13

    const/4 v0, 0x1

    sget-object v1, Lv0/f1;->a:Ljava/util/LinkedHashMap;

    monitor-enter v1

    :try_start_0
    invoke-virtual {v1, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_3

    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v4

    const-string v2, "animator_duration_scale"

    invoke-static {v2}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v5

    const/4 v2, 0x6

    const/4 v3, 0x0

    const/4 v6, -0x1

    invoke-static {v6, v2, v3}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v7

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-static {v2}, Landroid/support/v4/media/session/b;->D(Landroid/os/Looper;)Landroid/os/Handler;

    move-result-object v2

    new-instance v6, Lv0/e1;

    invoke-direct {v6, v7, v2}, Lv0/e1;-><init>(LS2/e;Landroid/os/Handler;)V

    new-instance v2, Lv0/d1;

    const/4 v9, 0x0

    move-object v3, v2

    move-object v8, p0

    invoke-direct/range {v3 .. v9}, Lv0/d1;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;Lv0/e1;LS2/e;Landroid/content/Context;Lu2/d;)V

    new-instance v3, LA/G;

    invoke-direct {v3, v2}, LA/G;-><init>(LD2/e;)V

    invoke-static {}, LQ2/y;->b()LQ2/m0;

    move-result-object v2

    sget-object v4, LQ2/F;->a:LX2/e;

    sget-object v4, LV2/n;->a:LR2/d;

    invoke-static {v2, v4}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object v2

    new-instance v5, LT2/N;

    const-wide/16 v6, 0x0

    const-wide v8, 0x7fffffffffffffffL

    invoke-direct {v5, v6, v7, v8, v9}, LT2/N;-><init>(JJ)V

    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v4

    const-string v6, "animator_duration_scale"

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v4, v6, v7}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-static {v3, v0}, LT2/F;->f(LA/G;I)LT2/I;

    move-result-object v3

    invoke-static {v8}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v10

    iget-object v4, v3, LT2/I;->d:Ljava/lang/Object;

    move-object v11, v4

    check-cast v11, Lu2/i;

    iget-object v3, v3, LT2/I;->b:Ljava/lang/Object;

    move-object v6, v3

    check-cast v6, LT2/f;

    sget-object v3, LT2/J;->a:LT2/K;

    invoke-virtual {v5, v3}, LT2/N;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    sget-object v3, LQ2/x;->d:LQ2/x;

    goto :goto_0

    :cond_0
    sget-object v3, LQ2/x;->g:LQ2/x;

    :goto_0
    new-instance v12, LT2/w;

    const/4 v9, 0x0

    move-object v4, v12

    move-object v7, v10

    invoke-direct/range {v4 .. v9}, LT2/w;-><init>(LT2/N;LT2/f;LT2/x;Ljava/lang/Object;Lu2/d;)V

    invoke-static {v2, v11, v0}, LQ2/y;->h(Lu2/i;Lu2/i;Z)Lu2/i;

    move-result-object v2

    sget-object v4, LQ2/F;->a:LX2/e;

    if-eq v2, v4, :cond_1

    sget-object v5, Lu2/e;->d:Lu2/e;

    invoke-interface {v2, v5}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v5

    if-nez v5, :cond_1

    invoke-interface {v2, v4}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object v2

    :cond_1
    sget-object v4, LQ2/x;->e:LQ2/x;

    if-ne v3, v4, :cond_2

    new-instance v0, LQ2/g0;

    invoke-direct {v0, v2, v12}, LQ2/g0;-><init>(Lu2/i;LD2/e;)V

    goto :goto_1

    :cond_2
    new-instance v4, LQ2/B;

    invoke-direct {v4, v2, v0, v0}, LQ2/B;-><init>(Lu2/i;ZI)V

    move-object v0, v4

    :goto_1
    invoke-virtual {v0, v3, v0, v12}, LQ2/a;->e0(LQ2/x;LQ2/a;LD2/e;)V

    new-instance v2, LT2/A;

    invoke-direct {v2, v10}, LT2/A;-><init>(LT2/y;)V

    invoke-interface {v1, p0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_3
    :goto_2
    check-cast v2, LT2/O;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-object v2

    :goto_3
    monitor-exit v1

    throw p0
.end method

.method public static final b(Landroid/view/View;)LJ/r;
    .locals 1

    const v0, 0x7f070027

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, LJ/r;

    if-eqz v0, :cond_0

    check-cast p0, LJ/r;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method
