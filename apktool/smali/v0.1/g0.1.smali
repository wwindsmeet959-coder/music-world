.class public final Lv0/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/I0;


# instance fields
.field public final a:LJ0/x;


# direct methods
.method public constructor <init>(LJ0/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/g0;->a:LJ0/x;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Lv0/g0;->a:LJ0/x;

    iget-object v0, v0, LJ0/x;->a:LJ0/r;

    invoke-interface {v0}, LJ0/r;->f()V

    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lv0/g0;->a:LJ0/x;

    iget-object v1, v0, LJ0/x;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ0/C;

    if-eqz v1, :cond_0

    iget-object v0, v0, LJ0/x;->a:LJ0/r;

    invoke-interface {v0}, LJ0/r;->d()V

    :cond_0
    return-void
.end method
