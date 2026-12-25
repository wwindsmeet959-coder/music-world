.class public final Lh1/j;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:LE2/w;

.field public h:Lh1/P;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lh1/k;

.field public k:I


# direct methods
.method public constructor <init>(Lh1/k;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lh1/j;->j:Lh1/k;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh1/j;->i:Ljava/lang/Object;

    iget p1, p0, Lh1/j;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/j;->k:I

    iget-object p1, p0, Lh1/j;->j:Lh1/k;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lh1/k;->a(Lh1/g;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
