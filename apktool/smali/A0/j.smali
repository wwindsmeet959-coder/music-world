.class public final LA0/j;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LA0/k;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LA0/k;

.field public g:I


# direct methods
.method public constructor <init>(LA0/k;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LA0/j;->f:LA0/k;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LA0/j;->e:Ljava/lang/Object;

    iget p1, p0, LA0/j;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LA0/j;->g:I

    iget-object p1, p0, LA0/j;->f:LA0/k;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LA0/k;->b(FLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
