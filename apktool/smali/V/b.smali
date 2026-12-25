.class public final LV/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/h;


# static fields
.field public static final d:LV/i;

.field public static final e:LV/i;

.field public static final f:LV/i;

.field public static final g:LV/i;

.field public static final h:LV/i;

.field public static final i:LV/i;

.field public static final j:LV/i;

.field public static final k:LV/i;

.field public static final l:LV/i;

.field public static final m:LV/h;

.field public static final n:LV/h;

.field public static final o:LV/h;

.field public static final p:LV/g;

.field public static final q:LV/g;

.field public static final r:LV/g;

.field public static final synthetic s:LV/b;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LV/i;

    const/high16 v1, -0x40800000    # -1.0f

    invoke-direct {v0, v1, v1}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->d:LV/i;

    new-instance v0, LV/i;

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->e:LV/i;

    new-instance v0, LV/i;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v3, v1}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->f:LV/i;

    new-instance v0, LV/i;

    invoke-direct {v0, v1, v2}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->g:LV/i;

    new-instance v0, LV/i;

    invoke-direct {v0, v2, v2}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->h:LV/i;

    new-instance v0, LV/i;

    invoke-direct {v0, v3, v2}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->i:LV/i;

    new-instance v0, LV/i;

    invoke-direct {v0, v1, v3}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->j:LV/i;

    new-instance v0, LV/i;

    invoke-direct {v0, v2, v3}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->k:LV/i;

    new-instance v0, LV/i;

    invoke-direct {v0, v3, v3}, LV/i;-><init>(FF)V

    sput-object v0, LV/b;->l:LV/i;

    new-instance v0, LV/h;

    invoke-direct {v0, v1}, LV/h;-><init>(F)V

    sput-object v0, LV/b;->m:LV/h;

    new-instance v0, LV/h;

    invoke-direct {v0, v2}, LV/h;-><init>(F)V

    sput-object v0, LV/b;->n:LV/h;

    new-instance v0, LV/h;

    invoke-direct {v0, v3}, LV/h;-><init>(F)V

    sput-object v0, LV/b;->o:LV/h;

    new-instance v0, LV/g;

    invoke-direct {v0, v1}, LV/g;-><init>(F)V

    sput-object v0, LV/b;->p:LV/g;

    new-instance v0, LV/g;

    invoke-direct {v0, v2}, LV/g;-><init>(F)V

    sput-object v0, LV/b;->q:LV/g;

    new-instance v0, LV/g;

    invoke-direct {v0, v3}, LV/g;-><init>(F)V

    sput-object v0, LV/b;->r:LV/g;

    new-instance v0, LV/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LV/b;->s:LV/b;

    return-void
.end method
