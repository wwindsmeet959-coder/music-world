.class public final Lt/o;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Ls0/Q;

.field public final synthetic f:Ls0/G;

.field public final synthetic g:Ls0/J;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:Lt/q;


# direct methods
.method public constructor <init>(Ls0/Q;Ls0/G;Ls0/J;IILt/q;)V
    .locals 0

    iput-object p1, p0, Lt/o;->e:Ls0/Q;

    iput-object p2, p0, Lt/o;->f:Ls0/G;

    iput-object p3, p0, Lt/o;->g:Ls0/J;

    iput p4, p0, Lt/o;->h:I

    iput p5, p0, Lt/o;->i:I

    iput-object p6, p0, Lt/o;->j:Lt/q;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v0, p1

    check-cast v0, Ls0/P;

    iget-object p1, p0, Lt/o;->g:Ls0/J;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    iget-object p1, p0, Lt/o;->j:Lt/q;

    iget-object v6, p1, Lt/q;->a:LV/d;

    iget v4, p0, Lt/o;->h:I

    iget v5, p0, Lt/o;->i:I

    iget-object v1, p0, Lt/o;->e:Ls0/Q;

    iget-object v2, p0, Lt/o;->f:Ls0/G;

    invoke-static/range {v0 .. v6}, Lt/n;->b(Ls0/P;Ls0/Q;Ls0/G;LP0/k;IILV/d;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
