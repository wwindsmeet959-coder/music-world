.class public final Lr/x0;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lo0/A;

.field public e:Lo0/j;

.field public f:Z

.field public synthetic g:Ljava/lang/Object;

.field public h:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lr/x0;->g:Ljava/lang/Object;

    iget p1, p0, Lr/x0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/x0;->h:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    invoke-static {p1, v0, p1, p0}, Lr/V0;->b(Lo0/A;ZLo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
