.class public abstract LC/L;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo/o;

.field public static final b:Lo/n0;

.field public static final c:J

.field public static final d:Lo/S;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lo/o;

    const/high16 v1, 0x7fc00000    # Float.NaN

    invoke-direct {v0, v1, v1}, Lo/o;-><init>(FF)V

    sput-object v0, LC/L;->a:Lo/o;

    sget-object v0, LC/F;->f:LC/F;

    sget-object v1, LC/F;->g:LC/F;

    sget-object v2, Lo/o0;->a:Lo/n0;

    new-instance v2, Lo/n0;

    invoke-direct {v2, v0, v1}, Lo/n0;-><init>(LD2/c;LD2/c;)V

    sput-object v2, LC/L;->b:Lo/n0;

    const v0, 0x3c23d70a    # 0.01f

    invoke-static {v0, v0}, La/a;->P(FF)J

    move-result-wide v0

    sput-wide v0, LC/L;->c:J

    new-instance v2, Lo/S;

    new-instance v3, Lb0/c;

    invoke-direct {v3, v0, v1}, Lb0/c;-><init>(J)V

    invoke-direct {v2, v3}, Lo/S;-><init>(Ljava/lang/Object;)V

    sput-object v2, LC/L;->d:Lo/S;

    return-void
.end method
