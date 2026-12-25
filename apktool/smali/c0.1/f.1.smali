.class public final Lc0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc0/z;


# static fields
.field public static d:Z = true


# instance fields
.field public final a:Lv0/t;

.field public final b:Ljava/lang/Object;

.field public c:Lg0/b;


# direct methods
.method public constructor <init>(Lv0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc0/f;->a:Lv0/t;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc0/f;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lf0/b;)V
    .locals 2

    iget-object v0, p0, Lc0/f;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p1, Lf0/b;->r:Z

    if-nez v1, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p1, Lf0/b;->r:Z

    invoke-virtual {p1}, Lf0/b;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final b()Lf0/b;
    .locals 5

    iget-object v0, p0, Lc0/f;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc0/f;->a:Lv0/t;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_0

    invoke-static {v1}, Lc0/e;->a(Landroid/view/View;)J

    :cond_0
    if-lt v2, v3, :cond_1

    new-instance v1, Lf0/g;

    invoke-direct {v1}, Lf0/g;-><init>()V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    sget-boolean v1, Lc0/f;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_2

    :try_start_1
    new-instance v1, Lf0/e;

    iget-object v2, p0, Lc0/f;->a:Lv0/t;

    new-instance v3, Lc0/s;

    invoke-direct {v3}, Lc0/s;-><init>()V

    new-instance v4, Le0/b;

    invoke-direct {v4}, Le0/b;-><init>()V

    invoke-direct {v1, v2, v3, v4}, Lf0/e;-><init>(Lv0/t;Lc0/s;Le0/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    const/4 v1, 0x0

    :try_start_2
    sput-boolean v1, Lc0/f;->d:Z

    new-instance v1, Lf0/i;

    iget-object v2, p0, Lc0/f;->a:Lv0/t;

    invoke-virtual {p0, v2}, Lc0/f;->c(Lv0/t;)Lg0/a;

    move-result-object v2

    invoke-direct {v1, v2}, Lf0/i;-><init>(Lg0/a;)V

    goto :goto_0

    :cond_2
    new-instance v1, Lf0/i;

    iget-object v2, p0, Lc0/f;->a:Lv0/t;

    invoke-virtual {p0, v2}, Lc0/f;->c(Lv0/t;)Lg0/a;

    move-result-object v2

    invoke-direct {v1, v2}, Lf0/i;-><init>(Lg0/a;)V

    :goto_0
    new-instance v2, Lf0/b;

    invoke-direct {v2, v1}, Lf0/b;-><init>(Lf0/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    return-object v2

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final c(Lv0/t;)Lg0/a;
    .locals 3

    iget-object v0, p0, Lc0/f;->c:Lg0/b;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lg0/b;

    invoke-direct {v1, v0}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const v2, 0x7f070034

    invoke-virtual {v1, v2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/4 v0, -0x1

    invoke-virtual {p1, v1, v0}, Lv0/t;->addView(Landroid/view/View;I)V

    iput-object v1, p0, Lc0/f;->c:Lg0/b;

    move-object v0, v1

    :cond_0
    return-object v0
.end method
