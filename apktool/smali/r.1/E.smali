.class public final Lr/E;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LD2/c;

.field public e:Lo0/A;

.field public f:Lr/T;

.field public g:Lo0/A;

.field public h:LE2/v;

.field public synthetic i:Ljava/lang/Object;

.field public j:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lr/E;->i:Ljava/lang/Object;

    iget p1, p0, Lr/E;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/E;->j:I

    const/4 p1, 0x0

    const-wide/16 v0, 0x0

    invoke-static {p1, v0, v1, p1, p0}, Lr/F;->e(Lo0/A;JLA/J;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
