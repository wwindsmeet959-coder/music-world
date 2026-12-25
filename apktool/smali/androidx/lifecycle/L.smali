.class public final Landroidx/lifecycle/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/r;
.implements Ljava/io/Closeable;


# instance fields
.field public final d:Ljava/lang/String;

.field public final e:Landroidx/lifecycle/K;

.field public f:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/lifecycle/K;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/L;->d:Ljava/lang/String;

    iput-object p2, p0, Landroidx/lifecycle/L;->e:Landroidx/lifecycle/K;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 0

    return-void
.end method

.method public final f(Landroidx/lifecycle/t;Landroidx/lifecycle/n;)V
    .locals 1

    sget-object v0, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne p2, v0, :cond_0

    const/4 p2, 0x0

    iput-boolean p2, p0, Landroidx/lifecycle/L;->f:Z

    invoke-interface {p1}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    :cond_0
    return-void
.end method

.method public final k(Landroidx/lifecycle/v;Lx1/e;)V
    .locals 1

    const-string v0, "registry"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lifecycle"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Landroidx/lifecycle/L;->f:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/lifecycle/L;->f:Z

    invoke-virtual {p1, p0}, Landroidx/lifecycle/v;->a(Landroidx/lifecycle/s;)V

    iget-object p1, p0, Landroidx/lifecycle/L;->e:Landroidx/lifecycle/K;

    iget-object v0, p0, Landroidx/lifecycle/L;->d:Ljava/lang/String;

    iget-object p1, p1, Landroidx/lifecycle/K;->e:Lx1/d;

    invoke-virtual {p2, v0, p1}, Lx1/e;->c(Ljava/lang/String;Lx1/d;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already attached to lifecycleOwner"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
