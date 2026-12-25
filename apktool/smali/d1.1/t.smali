.class public final Ld1/t;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ld1/A;

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;Ld1/A;)V
    .locals 0

    iput-object p2, p0, Ld1/t;->a:Ld1/A;

    iput-object p1, p0, Ld1/t;->b:Landroid/view/View;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    iget-object p1, p0, Ld1/t;->a:Ld1/A;

    iget-object v0, p1, Ld1/A;->a:Ld1/z;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Ld1/z;->c(F)V

    iget-object v0, p0, Ld1/t;->b:Landroid/view/View;

    invoke-static {v0, p1}, Ld1/v;->d(Landroid/view/View;Ld1/A;)V

    return-void
.end method
