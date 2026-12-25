.class public final Lr/L;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lr/n0;

.field public e:Lr/u;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lr/n0;

.field public h:I


# direct methods
.method public constructor <init>(Lr/n0;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lr/L;->g:Lr/n0;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lr/L;->f:Ljava/lang/Object;

    iget p1, p0, Lr/L;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/L;->h:I

    iget-object p1, p0, Lr/L;->g:Lr/n0;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lr/n0;->N0(Lr/n0;Lr/u;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
