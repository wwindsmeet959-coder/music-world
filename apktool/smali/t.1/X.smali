.class public final Lt/X;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;


# instance fields
.field public q:F

.field public r:F

.field public s:Z


# virtual methods
.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 2

    invoke-interface {p2, p3, p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget p3, p2, Ls0/Q;->d:I

    iget p4, p2, Ls0/Q;->e:I

    new-instance v0, LS/h;

    const/4 v1, 0x6

    invoke-direct {v0, p0, p2, p1, v1}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p3, p4, p2, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method
