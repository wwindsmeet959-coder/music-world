.class public final LK1/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LK1/h;

.field public final synthetic f:LP1/i;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:LP1/m;

.field public final synthetic i:LF1/c;

.field public final synthetic j:LN1/b;

.field public final synthetic k:LK1/j;


# direct methods
.method public constructor <init>(LK1/h;LP1/i;Ljava/lang/Object;LP1/m;LF1/c;LN1/b;LK1/j;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LK1/g;->e:LK1/h;

    iput-object p2, p0, LK1/g;->f:LP1/i;

    iput-object p3, p0, LK1/g;->g:Ljava/lang/Object;

    iput-object p4, p0, LK1/g;->h:LP1/m;

    iput-object p5, p0, LK1/g;->i:LF1/c;

    iput-object p6, p0, LK1/g;->j:LN1/b;

    iput-object p7, p0, LK1/g;->k:LK1/j;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 9

    new-instance p1, LK1/g;

    iget-object v6, p0, LK1/g;->j:LN1/b;

    iget-object v7, p0, LK1/g;->k:LK1/j;

    iget-object v1, p0, LK1/g;->e:LK1/h;

    iget-object v2, p0, LK1/g;->f:LP1/i;

    iget-object v3, p0, LK1/g;->g:Ljava/lang/Object;

    iget-object v4, p0, LK1/g;->h:LP1/m;

    iget-object v5, p0, LK1/g;->i:LF1/c;

    move-object v0, p1

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, LK1/g;-><init>(LK1/h;LP1/i;Ljava/lang/Object;LP1/m;LF1/c;LN1/b;LK1/j;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LK1/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LK1/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LK1/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LK1/g;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v3, p0, LK1/g;->e:LK1/h;

    iget-object v4, p0, LK1/g;->f:LP1/i;

    iget-object v5, p0, LK1/g;->g:Ljava/lang/Object;

    iget-object v6, p0, LK1/g;->h:LP1/m;

    iget-object v7, p0, LK1/g;->i:LF1/c;

    iput v2, p0, LK1/g;->d:I

    move-object v8, p0

    invoke-static/range {v3 .. v8}, LK1/h;->b(LK1/h;LP1/i;Ljava/lang/Object;LP1/m;LF1/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, LK1/a;

    iget-object v0, p0, LK1/g;->e:LK1/h;

    iget-object v0, v0, LK1/h;->b:LS1/k;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, LS1/k;->d:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF1/l;

    if-eqz v1, :cond_3

    iget-object v3, v0, LS1/k;->e:Landroid/content/Context;

    if-nez v3, :cond_4

    iget-object v1, v1, LF1/l;->a:Landroid/content/Context;

    iput-object v1, v0, LS1/k;->e:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_3
    invoke-virtual {v0}, LS1/k;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    :goto_1
    monitor-exit v0

    iget-object v0, p0, LK1/g;->e:LK1/h;

    iget-object v0, v0, LK1/h;->d:LA/G;

    iget-object v1, p0, LK1/g;->j:LN1/b;

    iget-object v3, p0, LK1/g;->f:LP1/i;

    iget-object v3, v3, LP1/i;->p:LP1/b;

    iget-boolean v3, v3, LP1/b;->e:Z

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-nez v3, :cond_6

    :cond_5
    :goto_2
    move v0, v4

    goto :goto_4

    :cond_6
    iget-object v0, v0, LA/G;->e:Ljava/lang/Object;

    check-cast v0, LF1/l;

    iget-object v0, v0, LF1/l;->c:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LN1/d;

    if-eqz v0, :cond_5

    if-nez v1, :cond_7

    goto :goto_2

    :cond_7
    iget-object v3, p1, LK1/a;->a:Landroid/graphics/drawable/Drawable;

    instance-of v6, v3, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v6, :cond_8

    check-cast v3, Landroid/graphics/drawable/BitmapDrawable;

    goto :goto_3

    :cond_8
    move-object v3, v5

    :goto_3
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v3

    if-nez v3, :cond_9

    goto :goto_2

    :cond_9
    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    iget-boolean v7, p1, LK1/a;->b:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    const-string v8, "coil#is_sampled"

    invoke-interface {v6, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, p1, LK1/a;->d:Ljava/lang/String;

    if-eqz v7, :cond_a

    const-string v8, "coil#disk_cache_key"

    invoke-interface {v6, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    iget-object v7, v1, LN1/b;->e:Ljava/util/Map;

    invoke-static {v7}, LG2/a;->N(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v7

    new-instance v8, LN1/b;

    iget-object v1, v1, LN1/b;->d:Ljava/lang/String;

    invoke-direct {v8, v1, v7}, LN1/b;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-static {v6}, LG2/a;->N(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    iget-object v0, v0, LN1/d;->a:LN1/i;

    invoke-interface {v0, v8, v3, v1}, LN1/i;->h(LN1/b;Landroid/graphics/Bitmap;Ljava/util/Map;)V

    move v0, v2

    :goto_4
    iget-object v7, p1, LK1/a;->a:Landroid/graphics/drawable/Drawable;

    iget-object v8, p0, LK1/g;->f:LP1/i;

    iget-object v9, p1, LK1/a;->c:LH1/f;

    iget-object v1, p0, LK1/g;->j:LN1/b;

    if-eqz v0, :cond_b

    move-object v10, v1

    goto :goto_5

    :cond_b
    move-object v10, v5

    :goto_5
    iget-object v11, p1, LK1/a;->d:Ljava/lang/String;

    iget-boolean v12, p1, LK1/a;->b:Z

    iget-object p1, p0, LK1/g;->k:LK1/j;

    sget-object v0, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    if-eqz p1, :cond_c

    iget-boolean p1, p1, LK1/j;->g:Z

    if-eqz p1, :cond_c

    move v13, v2

    goto :goto_6

    :cond_c
    move v13, v4

    :goto_6
    new-instance p1, LP1/p;

    move-object v6, p1

    invoke-direct/range {v6 .. v13}, LP1/p;-><init>(Landroid/graphics/drawable/Drawable;LP1/i;LH1/f;LN1/b;Ljava/lang/String;ZZ)V

    return-object p1

    :goto_7
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
