.class public final LG1/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ1/h;
.implements Ls0/s;


# instance fields
.field public final a:LT2/Q;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-wide v0, LG1/D;->a:J

    new-instance v2, LP0/a;

    invoke-direct {v2, v0, v1}, LP0/a;-><init>(J)V

    invoke-static {v2}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v0

    iput-object v0, p0, LG1/x;->a:LT2/Q;

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 3

    new-instance v0, LP0/a;

    invoke-direct {v0, p3, p4}, LP0/a;-><init>(J)V

    iget-object v1, p0, LG1/x;->a:LT2/Q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v0}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-interface {p2, p3, p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget p3, p2, Ls0/Q;->d:I

    iget p4, p2, Ls0/Q;->e:I

    new-instance v0, LG1/v;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, LG1/v;-><init>(Ls0/Q;I)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p3, p4, p2, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final f(LF1/i;)Ljava/lang/Object;
    .locals 3

    new-instance v0, LG1/q;

    iget-object v1, p0, LG1/x;->a:LT2/Q;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LG1/q;-><init>(LT2/Q;I)V

    invoke-static {v0, p1}, LT2/F;->j(LT2/f;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
