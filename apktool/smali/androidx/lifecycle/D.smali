.class public final Landroidx/lifecycle/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/r;


# instance fields
.field public final synthetic d:Landroidx/lifecycle/n;

.field public final synthetic e:LE2/w;

.field public final synthetic f:LQ2/w;

.field public final synthetic g:Landroidx/lifecycle/n;

.field public final synthetic h:LQ2/h;

.field public final synthetic i:LY2/c;

.field public final synthetic j:Lq1/b;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/n;LE2/w;LQ2/w;Landroidx/lifecycle/n;LQ2/h;LY2/c;Lq1/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/n;

    iput-object p2, p0, Landroidx/lifecycle/D;->e:LE2/w;

    iput-object p3, p0, Landroidx/lifecycle/D;->f:LQ2/w;

    iput-object p4, p0, Landroidx/lifecycle/D;->g:Landroidx/lifecycle/n;

    iput-object p5, p0, Landroidx/lifecycle/D;->h:LQ2/h;

    iput-object p6, p0, Landroidx/lifecycle/D;->i:LY2/c;

    iput-object p7, p0, Landroidx/lifecycle/D;->j:Lq1/b;

    return-void
.end method


# virtual methods
.method public final f(Landroidx/lifecycle/t;Landroidx/lifecycle/n;)V
    .locals 3

    iget-object p1, p0, Landroidx/lifecycle/D;->e:LE2/w;

    iget-object v0, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/n;

    const/4 v1, 0x0

    if-ne p2, v0, :cond_0

    new-instance p2, Landroidx/lifecycle/C;

    iget-object v0, p0, Landroidx/lifecycle/D;->i:LY2/c;

    iget-object v2, p0, Landroidx/lifecycle/D;->j:Lq1/b;

    invoke-direct {p2, v0, v2, v1}, Landroidx/lifecycle/C;-><init>(LY2/c;Lq1/b;Lu2/d;)V

    const/4 v0, 0x3

    iget-object v2, p0, Landroidx/lifecycle/D;->f:LQ2/w;

    invoke-static {v2, v1, v1, p2, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p2

    iput-object p2, p1, LE2/w;->d:Ljava/lang/Object;

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/D;->g:Landroidx/lifecycle/n;

    if-ne p2, v0, :cond_2

    iget-object v0, p1, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, LQ2/X;

    if-eqz v0, :cond_1

    invoke-interface {v0, v1}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iput-object v1, p1, LE2/w;->d:Ljava/lang/Object;

    :cond_2
    sget-object p1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_3

    sget-object p1, Lq2/y;->a:Lq2/y;

    iget-object p2, p0, Landroidx/lifecycle/D;->h:LQ2/h;

    invoke-virtual {p2, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :cond_3
    return-void
.end method
