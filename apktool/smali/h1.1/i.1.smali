.class public final Lh1/i;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lh1/m;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lh1/m;

.field public g:I


# direct methods
.method public constructor <init>(Lh1/m;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lh1/i;->f:Lh1/m;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh1/i;->e:Ljava/lang/Object;

    iget p1, p0, Lh1/i;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/i;->g:I

    iget-object p1, p0, Lh1/i;->f:Lh1/m;

    invoke-virtual {p1, p0}, Lh1/m;->b(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
