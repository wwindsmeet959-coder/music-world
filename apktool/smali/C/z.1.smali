.class public final LC/z;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lo0/A;

.field public e:Ly/m0;

.field public f:Lo0/s;

.field public synthetic g:Ljava/lang/Object;

.field public h:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LC/z;->g:Ljava/lang/Object;

    iget p1, p0, LC/z;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LC/z;->h:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p0}, LG2/a;->l(Lo0/A;Ly/m0;Lo0/i;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
