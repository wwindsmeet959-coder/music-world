.class public final Lh1/D;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/io/Serializable;

.field public g:LE2/w;

.field public h:Z

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lh1/P;

.field public l:I


# direct methods
.method public constructor <init>(Lh1/P;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lh1/D;->k:Lh1/P;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh1/D;->j:Ljava/lang/Object;

    iget p1, p0, Lh1/D;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/D;->l:I

    iget-object p1, p0, Lh1/D;->k:Lh1/P;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lh1/P;->e(Lh1/P;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
