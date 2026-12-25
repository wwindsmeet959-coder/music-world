.class final Ll2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll2/b$e;,
        Ll2/b$c;,
        Ll2/b$d;,
        Ll2/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ln2/b<",
        "Lh2/b;",
        ">;"
    }
.end annotation


# instance fields
.field private final d:Landroidx/lifecycle/Y;

.field private final e:Landroid/content/Context;

.field private volatile f:Lh2/b;

.field private final g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lc/l;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Ll2/b;->g:Ljava/lang/Object;

    iput-object p1, p0, Ll2/b;->d:Landroidx/lifecycle/Y;

    iput-object p1, p0, Ll2/b;->e:Landroid/content/Context;

    return-void
.end method

.method private a()Lh2/b;
    .locals 2

    iget-object v0, p0, Ll2/b;->d:Landroidx/lifecycle/Y;

    iget-object v1, p0, Ll2/b;->e:Landroid/content/Context;

    invoke-direct {p0, v0, v1}, Ll2/b;->d(Landroidx/lifecycle/Y;Landroid/content/Context;)Landroidx/lifecycle/X;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v1, Ll2/b$c;

    invoke-static {v1}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/X;->a(LE2/f;)Landroidx/lifecycle/T;

    move-result-object v0

    check-cast v0, Ll2/b$c;

    invoke-virtual {v0}, Ll2/b$c;->f()Lh2/b;

    move-result-object v0

    return-object v0
.end method

.method private d(Landroidx/lifecycle/Y;Landroid/content/Context;)Landroidx/lifecycle/X;
    .locals 3

    new-instance v0, Landroidx/lifecycle/X;

    new-instance v1, Ll2/b$a;

    invoke-direct {v1, p0, p2}, Ll2/b$a;-><init>(Ll2/b;Landroid/content/Context;)V

    const-string p2, "owner"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object p2, p1

    check-cast p2, Lc/l;

    invoke-virtual {p2}, Lc/l;->d()LP1/n;

    move-result-object p2

    instance-of v2, p1, Landroidx/lifecycle/j;

    if-eqz v2, :cond_0

    check-cast p1, Landroidx/lifecycle/j;

    check-cast p1, Lc/l;

    invoke-virtual {p1}, Lc/l;->c()Lr1/d;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, Lr1/a;->b:Lr1/a;

    :goto_0
    invoke-direct {v0, p2, v1, p1}, Landroidx/lifecycle/X;-><init>(LP1/n;Landroidx/lifecycle/V;Lr1/c;)V

    return-object v0
.end method


# virtual methods
.method public b()Lh2/b;
    .locals 2

    iget-object v0, p0, Ll2/b;->f:Lh2/b;

    if-nez v0, :cond_1

    iget-object v0, p0, Ll2/b;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Ll2/b;->f:Lh2/b;

    if-nez v1, :cond_0

    invoke-direct {p0}, Ll2/b;->a()Lh2/b;

    move-result-object v1

    iput-object v1, p0, Ll2/b;->f:Lh2/b;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    iget-object v0, p0, Ll2/b;->f:Lh2/b;

    return-object v0
.end method

.method public c()Ll2/f;
    .locals 2

    iget-object v0, p0, Ll2/b;->d:Landroidx/lifecycle/Y;

    iget-object v1, p0, Ll2/b;->e:Landroid/content/Context;

    invoke-direct {p0, v0, v1}, Ll2/b;->d(Landroidx/lifecycle/Y;Landroid/content/Context;)Landroidx/lifecycle/X;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v1, Ll2/b$c;

    invoke-static {v1}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/X;->a(LE2/f;)Landroidx/lifecycle/T;

    move-result-object v0

    check-cast v0, Ll2/b$c;

    invoke-virtual {v0}, Ll2/b$c;->g()Ll2/f;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generatedComponent()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Ll2/b;->b()Lh2/b;

    move-result-object v0

    return-object v0
.end method
