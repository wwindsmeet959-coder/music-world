.class public final Lr/W0;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lr/Y0;

.field public e:Lq2/e;

.field public f:LD2/a;

.field public g:F

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lr/Y0;

.field public j:I


# direct methods
.method public constructor <init>(Lr/Y0;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lr/W0;->i:Lr/Y0;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lr/W0;->h:Ljava/lang/Object;

    iget p1, p0, Lr/W0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/W0;->j:I

    iget-object p1, p0, Lr/W0;->i:Lr/Y0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, Lr/Y0;->a(LS/h;Lh3/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
