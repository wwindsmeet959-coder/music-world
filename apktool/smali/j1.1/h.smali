.class public final Lj1/h;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lj1/i;

.field public e:Ljava/lang/Object;

.field public f:Lu3/z;

.field public g:Ljava/lang/Object;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lj1/i;

.field public j:I


# direct methods
.method public constructor <init>(Lj1/i;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lj1/h;->i:Lj1/i;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lj1/h;->h:Ljava/lang/Object;

    iget p1, p0, Lj1/h;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lj1/h;->j:I

    iget-object p1, p0, Lj1/h;->i:Lj1/i;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lj1/i;->b(Lh1/O;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
